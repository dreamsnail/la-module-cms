package com.kylin.cms.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kylin.cms.common.enums.CmsRedisKeys;
import com.kylin.cms.entity.Article;
import com.kylin.cms.mapper.ArticleMapper;
import com.kylin.common.core.service.impl.DataServiceImpl;
import com.kylin.common.redis.service.RedisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 文章资讯业务层
 * 
 * @author wuhao
 * @version 1.0 - 2023-07-24
 */
@Service
public class ArticleService extends DataServiceImpl<ArticleMapper, Article>
{

    @Autowired
    private RedisService redisService;

    /**
     * 从缓存中获取首页资讯列表
     * @return
     * @author wuhao
     * @version 1.0.0 - 2023/8/2
     */
    public List<Article> getHomeList() {
        List<Article> articleList = redisService.getCacheList(CmsRedisKeys.CMS_ARTICLE_HOME_LIST.key());
        if(articleList.isEmpty()) {
            articleList = mapper.selectList(new QueryWrapper<Article>().eq("is_home", "Y"));
            if(!articleList.isEmpty()) {
                redisService.setCacheList(CmsRedisKeys.CMS_ARTICLE_HOME_LIST.key(), articleList);
            }
        }
        return articleList;
    }

    @Override
    public void clearCache() {
        redisService.deleteObject(CmsRedisKeys.CMS_ARTICLE_HOME_LIST.key());
    }

}
