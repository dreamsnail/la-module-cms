package com.kylin.cms.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kylin.cms.common.enums.CmsRedisKeys;
import com.kylin.cms.entity.Module;
import com.kylin.cms.mapper.ModuleMapper;
import com.kylin.common.core.service.impl.DataServiceImpl;
import com.kylin.common.redis.service.RedisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 功能模块业务层
 * 
 * @author wuhao
 * @version 1.0 - 2025-10-23
 */
@Service
public class ModuleService extends DataServiceImpl<ModuleMapper, Module>
{

    @Autowired
    private RedisService redisService;

    /**
     * 从缓存中获取模块列表
     * @return
     * @author wuhao
     * @version 1.0.0 - 2025-10-23
     */
    public List<Module> getModuleList() {
        List<Module> moduleList = redisService.getCacheList(CmsRedisKeys.CMS_MODULE_LIST.key());
        if(moduleList.isEmpty()) {
            moduleList = mapper.selectList(new QueryWrapper<Module>()
                .eq("is_show", "1")
                .orderByAsc("show_sort"));
            if(!moduleList.isEmpty()) {
                redisService.setCacheList(CmsRedisKeys.CMS_MODULE_LIST.key(), moduleList);
            }
        }
        return moduleList;
    }

    @Override
    public void clearCache() {
        redisService.deleteObject(CmsRedisKeys.CMS_MODULE_LIST.key());
    }

}

