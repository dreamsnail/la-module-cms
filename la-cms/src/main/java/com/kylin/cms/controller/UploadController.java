package com.kylin.cms.controller;

import com.kylin.common.core.annotation.NoApiInterceptor;
import com.kylin.common.core.beans.ResultBean;
import com.kylin.common.core.exception.ServiceException;
import com.kylin.common.oss.enums.FileType;
import com.kylin.common.oss.service.OssService;
import com.kylin.common.oss.strategy.impl.DatePathStrategy;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.Map;

/**
 * 通用控制器
 * @author wuhao
 * @version 1.0 - 2024/12/14
 */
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
}
