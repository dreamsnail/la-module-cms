package com.kylin.cms.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.kylin.cms.entity.Article;
import cn.dev33.satoken.annotation.SaCheckPermission;
import com.kylin.cms.entity.Category;
import com.kylin.cms.service.ArticleService;
import com.kylin.cms.service.CategoryService;
import com.kylin.cms.service.TrendService;
import com.kylin.common.core.beans.ResultBean;
import com.kylin.common.core.entity.Page;
import com.kylin.common.core.security.SecurityUtils;
import com.kylin.common.core.security.domain.LoginUser;
import com.kylin.common.core.validator.Assert;
import com.kylin.common.log.annotation.Log;
import com.kylin.common.log.enums.BusinessType;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 文章资讯控制层
 * 
 * @author wuhao
 * @version 1.0 - 2023-07-24
 */
@RestController
@RequestMapping("/cms/article")
public class ArticleController
{
    @Autowired
    private ArticleService articleService;

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private TrendService trendService;

	/**
     * 查询文章资讯列表
     */
    @SaCheckPermission("cms:article:list")
    @GetMapping("/list")
    public ResultBean<Page<Article>> list(Article article)
    {

        List<Long> categoryIds = new ArrayList<>();
        if(article.getCategoryId() != null) {
            List<Category> categories = categoryService.getBaseMapper().selectList(new LambdaQueryWrapper<Category>()
                    .and(t -> t.like(Category::getParentIds, "," + article.getCategoryId() + ",").or().eq(Category::getId, article.getCategoryId()))
                    .eq(Category::getStatus, "0")
            );
            categoryIds = categories.stream().map(Category::getId).collect(Collectors.toList());
        }

        // 搜索条件
        article.getQueryWrapper().apply( " t1.category_id = t2.id ")
                    .like(StringUtils.isNotBlank(article.getTitle()), "t1.title", article.getTitle())
                    .in(!CollectionUtils.isEmpty(categoryIds), "t1.category_id", categoryIds)
                    .eq(ObjectUtils.isNotEmpty(article.getParentId()), "t1.parent_id", article.getParentId())
                    .eq(StringUtils.isNotBlank(article.getIsShow()), "t1.is_show", article.getIsShow())
                    .eq(ObjectUtils.isNotEmpty(article.getShowSort()), "t1.show_sort", article.getShowSort())
                    .eq(article.getStatus() != null, "t1.status", article.getStatus())
                    .orderByDesc("t1.show_sort").orderByDesc("t1.create_time")
        ;
        Page<Article> page = new Page<Article>();
        page = articleService.listPage(page,article);

        return ResultBean.onSuccess(page);
    }

    /**
     * 根据父类ID查询所有子分类下的文章
     */
    @GetMapping("/listByParentId/{parentId}")
    public ResultBean<List<Article>> listByParentId(@PathVariable Long parentId)
    {
        // 非空校验
        Assert.isBlank("父类ID不能为空", parentId);
        List<Article> articles = articleService.getByParentId(parentId);
        return ResultBean.onSuccess(articles);
    }

    /**
     * 根据分类ID及其子分类查询文章（包含分类信息）
     * 先查询大类，再查询子类下的所有文章
     */
    @GetMapping("/listByCategoryAndChildren/{categoryId}")
    public ResultBean<List<Article>> listByCategoryAndChildren(@PathVariable String categoryId)
    {
        // 非空校验
        Assert.isBlank("分类ID不能为空", categoryId);
        List<Article> articles = articleService.getByCategoryAndChildren(categoryId);
        return ResultBean.onSuccess(articles);
    }

    /**
     * 根据分类层级查询文章
     * @param categoryId 分类ID
     * @param includeChildren 是否包含子分类，默认为true
     */
    @GetMapping("/listByCategory/{categoryId}")
    public ResultBean<List<Article>> listByCategory(
            @PathVariable String categoryId,
            @RequestParam(defaultValue = "true") boolean includeChildren)
    {
        // 非空校验
        Assert.isBlank("分类ID不能为空", categoryId);
        List<Article> articles = articleService.getArticlesByCategory(categoryId, includeChildren);
        return ResultBean.onSuccess(articles);
    }

	/**
     * 获取文章资讯详细信息
     */
    @SaCheckPermission("cms:article:query")
    @GetMapping(value = "/{articleId}")
    public ResultBean<Article> getInfo(@PathVariable Long articleId)
    {
        // 非空校验
        Assert.isBlank("查询编号不能为空", articleId);
        Article article = articleService.getById(articleId);
        return ResultBean.onSuccess(article);
    }

	/**
     * 新增文章资讯
     */
    @SaCheckPermission("cms:article:add")
    @Log(title = "文章资讯", businessType = BusinessType.INSERT)
    @PostMapping
    public ResultBean<Object> add(@RequestBody @Valid Article article)
    {
        int count = articleService.save(article);
        // 4.0：F8 —— TrendService.createArticleTrend 之前是写好了但从未被调用的孤儿方法，
        // 这里接上文章发布这个真实触发点
        LoginUser loginUser = SecurityUtils.getLoginUser();
        trendService.createArticleTrend(loginUser != null ? loginUser.getNickName() : "系统", article.getTitle());
        return ResultBean.onSuccess();
    }

	/*
     * 修改文章资讯
     */
    @SaCheckPermission("cms:article:edit")
    @Log(title = "文章资讯", businessType = BusinessType.UPDATE)
    @PutMapping
    public ResultBean<Object> edit(@RequestBody @Valid Article article)
    {
        int count = articleService.save(article);
        return ResultBean.onSuccess();
    }

	/**
     * 删除文章资讯
     */
    @SaCheckPermission("cms:article:remove")
    @Log(title = "文章资讯", businessType = BusinessType.DELETE)
    @DeleteMapping("/{articleIds}")
    public ResultBean<Object> remove(@PathVariable Long[] articleIds)
    {
        Assert.isBlank("请选择需要删除的数据" , articleIds);

        int count = articleService.deleteBatchIds(Arrays.asList(articleIds));
        return ResultBean.onSuccess().put("count", count);
    }

}
