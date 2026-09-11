package com.kylin.cms.service;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kylin.cms.common.enums.CmsRedisKeys;
import com.kylin.cms.entity.Article;
import com.kylin.cms.entity.Category;
import com.kylin.cms.mapper.ArticleMapper;
import com.kylin.cms.mapper.CategoryMapper;
import com.kylin.common.core.entity.Page;
import com.kylin.common.core.service.impl.DataServiceImpl;
import com.kylin.common.redis.service.RedisService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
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

    @Autowired
    private CategoryMapper categoryMapper;

    /**
     * 分页查询，并回填分类名称。
     * <p>
     * 分类名称原来靠 ArticleMapper.xml 里覆盖 selectPage 做联表查询带出来，但 MyBatis-Plus
     * 3.5.4 起 selectPage 变成了 default 方法、不再是可被 XML 覆盖的 MappedStatement，
     * 那套覆盖已经失效。这里改成查完之后按分类 ID 批量回填，既不用联表（避免表别名、
     * COUNT 语句改写、逻辑删除条件这一堆坑），也不会产生 N+1 查询。
     */
    @Override
    public Page<Article> listPage(Page<Article> page, Article entity) {
        return fillCategoryName(super.listPage(page, entity));
    }

    @Override
    public Page<Article> listPage(Page<Article> page, Wrapper<Article> queryWrapper) {
        return fillCategoryName(super.listPage(page, queryWrapper));
    }

    /**
     * 按分类 ID 批量回填 categoryName
     *
     * @param page 分页结果
     * @return 回填后的分页结果（原对象）
     */
    private Page<Article> fillCategoryName(Page<Article> page) {
        List<Article> records = page == null ? null : page.getRecords();
        if (records == null || records.isEmpty()) {
            return page;
        }
        Set<Long> categoryIds = records.stream()
                .map(Article::getCategoryId)
                .filter(StringUtils::isNumeric)
                .map(Long::valueOf)
                .collect(Collectors.toSet());
        if (categoryIds.isEmpty()) {
            return page;
        }
        Map<Long, String> nameById = categoryMapper
                .selectList(new QueryWrapper<Category>().select("id", "name").in("id", categoryIds))
                .stream()
                .collect(Collectors.toMap(Category::getId, Category::getName, (a, b) -> a, HashMap::new));
        records.forEach(article -> {
            if (StringUtils.isNumeric(article.getCategoryId())) {
                article.setCategoryName(nameById.get(Long.valueOf(article.getCategoryId())));
            }
        });
        return page;
    }

    /**
     * 从缓存中获取首页资讯列表
     * @param parentId 父类ID
     * @return
     * @author wuhao
     * @version 1.0.0 - 2023/8/2
     */
    public synchronized List<Article> getHomeList(Long parentId) {
        List<Article> articleList = redisService.getCacheList(CmsRedisKeys.CMS_ARTICLE_HOME_LIST.key());
        if(articleList.isEmpty()) {
            articleList = mapper.selectList(
                    new QueryWrapper<Article>().eq("is_home", "Y")
                            .eq("is_show", "Y")
            );
            if(!articleList.isEmpty()) {
                redisService.setCacheList(CmsRedisKeys.CMS_ARTICLE_HOME_LIST.key(), articleList);
            }
        }

        articleList = articleList.stream().filter(article -> article.getParentId().equals(parentId)).collect(Collectors.toList());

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
        redisService.deleteObject(CmsRedisKeys.CMS_ARTICLE_HOME_LIST.key());
    }

}
