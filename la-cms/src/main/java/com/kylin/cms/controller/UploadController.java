package com.kylin.cms.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import com.kylin.common.core.annotation.NoApiInterceptor;
import com.kylin.common.core.beans.ResultBean;
import com.kylin.common.core.exception.ServiceException;
import com.kylin.common.oss.enums.FileType;
import com.kylin.common.oss.service.OssService;
import com.kylin.common.oss.strategy.impl.DatePathStrategy;
import com.kylin.common.redis.service.RedisService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * 通用控制器
 * 
 * @author wuhao
 * @version 1.0 - 2024/12/14
 */
@Slf4j
@RequestMapping("/oss")
@RestController
public class UploadController {

    @Autowired
    private OssService ossService;

    @Autowired
    private DatePathStrategy datePathStrategy;

    @Autowired
    private RedisService redisService;

    /** 缓存键前缀 */
    private static final String CACHE_KEY_PREFIX = "oss:direct:upload:policy:";

    /** 缓存时间缓冲：提前5分钟过期，避免返回即将过期的凭证 */
    private static final long CACHE_BUFFER_TIME = 5 * 60;

    /** 默认最大文件大小：10MB */
    private static final long DEFAULT_MAX_FILE_SIZE = 10 * 1024 * 1024;

    /** 默认过期时间：30分钟 */
    private static final long DEFAULT_EXPIRE_TIME = 30 * 60 ;

    /**
     * 上传文件到对象存储
     *
     * @param file 待上传的文件
     * @param type 文件类型（ad、article、avatar、other 等，对应 FileType）
     * @return key（对象存储路径）和 url（访问地址）
     */
    @SaCheckLogin
    @NoApiInterceptor
    @PostMapping("/upload")
    public ResultBean<Object> importData(@RequestParam("file") MultipartFile file, @RequestParam("type") String type) {
        try {
            // 上传
            FileType fileType = FileType.getByPath(type);
            String key = ossService.upload(file, fileType, datePathStrategy);
            String url = ossService.getFileUrl(key);
            if (StringUtils.isBlank(url)) {
                throw new ServiceException("文件上传失败");
            }
            Map<String, String> resMap = new HashMap<>();
            resMap.put("key", key);
            resMap.put("url", url);
            return ResultBean.onSuccess(resMap);
        } catch (Exception e) {
            e.printStackTrace();
            return ResultBean.onFail("文件上传失败");
        }
    }

    /**
     * 获取前端直传凭证
     *
     * @param fileType    文件类型 (ad, article, avatar, other)
     * @param maxFileSize 最大文件大小（字节），可选，默认10MB
     * @param expireTime  过期时间（秒），可选，默认30分钟
     * @return 上传凭证信息
     */
    @SaCheckLogin
    @GetMapping("/direct/upload/policy")
    public ResultBean<Map<String, Object>> getDirectUploadPolicy(
            @RequestParam String fileType,
            @RequestParam(required = false) Long maxFileSize,
            @RequestParam(required = false) Long expireTime) {

        log.info("获取前端直传凭证，文件类型: {}, 最大大小: {}, 过期时间: {}", fileType, maxFileSize, expireTime);

        try {
            FileType type = FileType.getByPath(fileType);

            // 参数默认值处理
            long actualMaxFileSize = maxFileSize != null ? maxFileSize : DEFAULT_MAX_FILE_SIZE;
            long actualExpireTime = expireTime != null ? expireTime : DEFAULT_EXPIRE_TIME;

            // 生成缓存键
            String cacheKey = generateCacheKey(type, actualMaxFileSize, actualExpireTime);

            // 尝试从缓存获取
            Map<String, Object> cachedPolicy = redisService.getCacheObject(cacheKey);
            if (cachedPolicy != null) {
                log.info("从缓存获取直传凭证成功，文件类型: {}, 缓存键: {}", fileType, cacheKey);
                return ResultBean.onSuccess(cachedPolicy);
            }

            // 缓存中没有，调用OSS服务生成
            Map<String, Object> directUploadPolicy = ossService.getDirectUploadPolicy(type, maxFileSize, expireTime);

            // 缓存结果（提前5分钟过期，避免返回即将过期的凭证）
            if (directUploadPolicy != null) {
                long cacheTime = (actualExpireTime - CACHE_BUFFER_TIME); // 转换为秒
                if (cacheTime > 0) {
                    redisService.setCacheObject(cacheKey, directUploadPolicy, cacheTime, TimeUnit.SECONDS);
                    log.info("缓存直传凭证成功，文件类型: {}, 缓存时间: {}秒, 缓存键: {}",
                            fileType, cacheTime, cacheKey);
                }
            }

            return ResultBean.onSuccess(directUploadPolicy);
        } catch (Exception e) {
            log.error("获取前端直传凭证失败", e);
            throw new ServiceException("获取上传凭证失败");
        }
    }

    /**
     * 生成缓存键
     * 
     * @param fileType    文件类型
     * @param maxFileSize 最大文件大小
     * @param expireTime  过期时间
     * @return 缓存键
     */
    private String generateCacheKey(FileType fileType, long maxFileSize, long expireTime) {
        return CACHE_KEY_PREFIX + fileType.name() + ":" + maxFileSize + ":" + expireTime;
    }
}
