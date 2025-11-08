package com.kylin.cms.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kylin.cms.common.enums.CmsRedisKeys;
import com.kylin.cms.entity.Expert;
import com.kylin.cms.mapper.ExpertMapper;
import com.kylin.common.core.service.impl.DataServiceImpl;
import com.kylin.common.redis.service.RedisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 专家管理业务层
 * 
 * @author wuhao
 * @version 1.0 - 2025-10-24
 */
@Service
public class ExpertService extends DataServiceImpl<ExpertMapper, Expert>
{

    @Autowired
    private RedisService redisService;

    /**
     * 从缓存中获取专家列表
     * @return
     * @author wuhao
     * @version 1.0.0 - 2025-10-24
     */
    public List<Expert> getExpertList() {
        List<Expert> expertList = redisService.getCacheList(CmsRedisKeys.CMS_EXPERT_LIST.key());
        if(expertList.isEmpty()) {
            expertList = mapper.selectList(new QueryWrapper<Expert>()
                .eq("is_show", "1")
                .eq("status", "0")
                .orderByAsc("show_sort").orderByDesc("create_time"));
            if(!expertList.isEmpty()) {
                redisService.setCacheList(CmsRedisKeys.CMS_EXPERT_LIST.key(), expertList);
            }
        }
        return expertList;
    }

    /**
     * 从缓存中获取首页推荐专家列表
     * @return
     * @author wuhao
     * @version 1.0.0 - 2025-10-24
     */
    public List<Expert> getHomeExpertList() {
        List<Expert> expertList = redisService.getCacheList(CmsRedisKeys.CMS_EXPERT_HOME_LIST.key());
        if(expertList.isEmpty()) {
            expertList = mapper.selectList(new QueryWrapper<Expert>()
                .eq("is_show", "1")
                .eq("is_home", "1")
                .eq("status", "0")
                .orderByAsc("show_sort"));
            if(!expertList.isEmpty()) {
                redisService.setCacheList(CmsRedisKeys.CMS_EXPERT_HOME_LIST.key(), expertList);
            }
        }
        return expertList;
    }

    @Override
    public void clearCache() {
        redisService.deleteObject(CmsRedisKeys.CMS_EXPERT_LIST.key());
        redisService.deleteObject(CmsRedisKeys.CMS_EXPERT_HOME_LIST.key());
    }

}

