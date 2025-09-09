package com.kylin.cms.controller;

import com.kylin.common.core.annotation.NoApiInterceptor;
import com.kylin.common.core.beans.ResultBean;
import com.kylin.common.core.exception.ServiceException;
import com.kylin.common.oss.enums.FileType;
import com.kylin.common.oss.service.OssService;
import com.kylin.common.oss.strategy.impl.DatePathStrategy;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.Map;

/**
 * 通用控制器
 * @author wuhao
 * @version 1.0 - 2024/12/14
 */
@Slf4j
@RequestMapping("/cms/common")
@RestController
public class UploadController {

    @Autowired
    private OssService ossService;

    @Autowired
    private DatePathStrategy datePathStrategy;

    @NoApiInterceptor
    @PostMapping("/upload")
    public ResultBean<Object> importData(@RequestParam("file") MultipartFile file, @RequestParam("type") String type) {
        try {
            // 上传
            FileType fileType = FileType.getByPath(type);
            String key = ossService.upload(file, fileType, datePathStrategy);
            String url = ossService.getFileUrl(key);
            if(StringUtils.isBlank(url)) {
                throw  new ServiceException("文件上传失败");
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
     * @param expireTime  过期时间（毫秒），可选，默认30分钟
     * @return 上传凭证信息
     */
    @GetMapping("/direct/upload/policy")
    public ResultBean<Map<String, String>> getDirectUploadPolicy(
            @RequestParam String fileType,
            @RequestParam(required = false) Long maxFileSize,
            @RequestParam(required = false) Long expireTime) {

        log.info("获取前端直传凭证，文件类型: {}, 最大大小: {}, 过期时间: {}",fileType, maxFileSize, expireTime);

        try {
            FileType type = FileType.getByPath(fileType);
            Map<String, String> directUploadPolicy = ossService.getDirectUploadPolicy(type, maxFileSize, expireTime);
            return ResultBean.onSuccess(directUploadPolicy);
        } catch (Exception e) {
            log.error("获取前端直传凭证失败", e);
            throw new ServiceException("获取上传凭证失败");
        }
    }
}
