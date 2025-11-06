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
    /** 功能模块列表 */
    CMS_MODULE_LIST("cms:module:list"),
    /** 栏目分类列表 */
    CMS_CATEGORY_LIST("cms:category:list"),
    /** 专家列表 */
    CMS_EXPERT_LIST("cms:expert:list"),
    /** 首页推荐专家列表 */
    CMS_EXPERT_HOME_LIST("cms:expert:home:list"),
    /** 服务详情列表 */
    CMS_SERVICE_DETAIL_LIST("cms:serviceDetail:list"),
    /** 首页推荐服务详情列表 */
    CMS_SERVICE_DETAIL_HOME_LIST("cms:serviceDetail:home:list"),
    /** 系统动态列表 */
    CMS_TREND_LIST("cms:trend:list"),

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

