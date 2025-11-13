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
import java.util.stream.Collectors;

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
     * @param parentId 父类ID
     * @return
     * @author wuhao
     * @version 1.0.0 - 2023/8/2
     */
    public List<Article> getHomeList(Long parentId) {
        // 使用包含parentId的缓存键，避免不同parentId之间的数据混淆
        String cacheKey = CmsRedisKeys.CMS_ARTICLE_HOME_LIST.key() + ":" + parentId;
        List<Article> articleList = redisService.getCacheList(cacheKey);
        
        if(articleList.isEmpty()) {
            // 直接在数据库查询时就加上parentId条件，避免后续过滤
            articleList = mapper.selectList(
                    new QueryWrapper<Article>()
                            .eq("is_home", "Y")
                            .eq("is_show", "Y")
                            .eq("parent_id", parentId)
            );
            if(!articleList.isEmpty()) {
                redisService.setCacheList(cacheKey, articleList);
            }
        }

        return articleList;
    }

    /**
     * 根据父类ID查询所有子分类下的文章
     * @param parentId 父类ID
     * @return 文章列表
     * @author wuhao
     * @version 1.0.0 - 2023/10/30
     */
    public List<Article> getByParentId(Long parentId) {
        return mapper.selectByParentId(parentId);
    }

    /**
     * 根据分类ID及其子分类查询文章（包含分类信息）
     * 先查询大类，再查询子类下的所有文章
     * @param categoryId 分类ID
     * @return 文章列表
     * @author wuhao
     * @version 1.0.0 - 2023/10/30
     */
    public List<Article> getByCategoryAndChildren(String categoryId) {
        return mapper.selectByCategoryAndChildren(categoryId);
    }

    /**
     * 根据分类层级查询文章
     * 如果传入的是父分类ID，会查询该分类及其所有子分类下的文章
     * @param categoryId 分类ID
     * @param includeChildren 是否包含子分类，默认为true
     * @return 文章列表
     * @author wuhao
     * @version 1.0.0 - 2023/10/30
     */
    public List<Article> getArticlesByCategory(String categoryId, boolean includeChildren) {
        if (includeChildren) {
            // 查询该分类及其所有子分类下的文章
            return mapper.selectByCategoryAndChildren(categoryId);
        } else {
            // 只查询该分类下的文章
            QueryWrapper<Article> wrapper = new QueryWrapper<>();
            wrapper.eq("category_id", categoryId)
                   .eq("status", "0")
                   .eq("is_show", "1")
                   .orderByDesc("show_sort", "create_time");
            return mapper.selectList(wrapper);
        }
    }

    @Override
    public void clearCache() {
        // 清除所有首页文章相关的缓存（使用通配符模式）
        redisService.deleteObjects(CmsRedisKeys.CMS_ARTICLE_HOME_LIST.key() + ":*");
    }

}
