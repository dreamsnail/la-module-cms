package com.kylin.cms.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.kylin.cms.common.enums.CmsRedisKeys;
import com.kylin.cms.entity.Ad;
import com.kylin.cms.mapper.AdMapper;
import com.kylin.common.core.entity.DataEntity;
import com.kylin.common.core.service.impl.DataServiceImpl;
import com.kylin.common.redis.service.RedisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 广告位管理业务层
 * 
 * @author wuhao
 * @version 1.0 - 2023-07-24
 */
@Service
public class AdService extends DataServiceImpl<AdMapper, Ad>
{

    @Autowired
    private RedisService redisService;

    /**
     * 从缓存中获取广告列表
     * @return
     * @author wuhao
     * @version 1.0.0 - 2023/8/2
     */
    public List<Ad> getCacheList() {
        List<Ad> adList = redisService.getCacheList(CmsRedisKeys.CMS_AD_LIST.key());
        if(adList.isEmpty()) {
            adList = list(new LambdaQueryWrapper<Ad>().eq(Ad::getStatus, DataEntity.STATUS_NORMAL).orderByDesc(Ad::getUpdateTime));
            redisService.setCacheList(CmsRedisKeys.CMS_AD_LIST.key(), adList);
        }
        return adList;
    }

    @Override
    public void clearCache() {
        redisService.deleteObject(CmsRedisKeys.CMS_AD_LIST.key());
    }

}
