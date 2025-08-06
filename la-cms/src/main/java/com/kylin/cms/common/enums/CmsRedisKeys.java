package com.kylin.cms.common.enums;

import com.kylin.common.redis.keys.AbstractRedisKeys;

/**
 * 后台模块redis keys
 * @author wuhao
 * @version 1.0 - 2021/7/14
 */
public enum CmsRedisKeys implements AbstractRedisKeys {

    /** 广告列表 */
    CMS_AD_LIST("cms:ad:list"),
    /** 首页资讯 */
    CMS_ARTICLE_HOME_LIST("cms:article:home:list"),

    ;
    private String key;
    private Long expireTime = DEFAULT_EXPIRE_TIME;

    CmsRedisKeys(String key) {
        this.key = key;
    }


    CmsRedisKeys(String key, Long expireTime) {
        this.key = key;
        this.expireTime = expireTime;
    }

    @Override
    public String key() {
        return this.key ;
    }

    @Override
    public String key(String key) {
        return this.key + key;
    }

    @Override
    public Long expireTime() {
        return this.expireTime;
    }
}

