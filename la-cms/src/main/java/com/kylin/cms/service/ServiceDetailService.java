package com.kylin.cms.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kylin.cms.common.enums.CmsRedisKeys;
import com.kylin.cms.entity.ServiceDetail;
import com.kylin.cms.mapper.ServiceDetailMapper;
import com.kylin.common.core.service.impl.DataServiceImpl;
import com.kylin.common.redis.service.RedisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 服务详情业务层
 * 
 * @author wuhao
 * @version 1.0 - 2025-10-27
 */
@Service
public class ServiceDetailService extends DataServiceImpl<ServiceDetailMapper, ServiceDetail>
{

    @Autowired
    private RedisService redisService;

    /**
     * 从缓存中获取服务详情列表
     * @return
     * @author wuhao
     * @version 1.0.0 - 2025-10-27
     */
    public List<ServiceDetail> getServiceDetailList() {
        List<ServiceDetail> serviceDetailList = redisService.getCacheList(CmsRedisKeys.CMS_SERVICE_DETAIL_LIST.key());
        if(serviceDetailList.isEmpty()) {
            serviceDetailList = mapper.selectList(new QueryWrapper<ServiceDetail>()
                .eq("is_show", "1")
                .eq("status", "0")
                .orderByAsc("show_sort"));
            if(!serviceDetailList.isEmpty()) {
                redisService.setCacheList(CmsRedisKeys.CMS_SERVICE_DETAIL_LIST.key(), serviceDetailList);
            }
        }
        return serviceDetailList;
    }

    /**
     * 从缓存中获取首页推荐服务详情列表
     * @return
     * @author wuhao
     * @version 1.0.0 - 2025-10-27
     */
    public List<ServiceDetail> getHomeServiceDetailList() {
        List<ServiceDetail> serviceDetailList = redisService.getCacheList(CmsRedisKeys.CMS_SERVICE_DETAIL_HOME_LIST.key());
        if(serviceDetailList.isEmpty()) {
            serviceDetailList = mapper.selectList(new QueryWrapper<ServiceDetail>()
                .eq("is_show", "1")
                .eq("is_home", "1")
                .eq("status", "0")
                .orderByAsc("show_sort"));
            if(!serviceDetailList.isEmpty()) {
                redisService.setCacheList(CmsRedisKeys.CMS_SERVICE_DETAIL_HOME_LIST.key(), serviceDetailList);
            }
        }
        return serviceDetailList;
    }

    @Override
    public void clearCache() {
        redisService.deleteObject(CmsRedisKeys.CMS_SERVICE_DETAIL_LIST.key());
        redisService.deleteObject(CmsRedisKeys.CMS_SERVICE_DETAIL_HOME_LIST.key());
    }

}

