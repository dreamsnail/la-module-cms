package com.kylin.cms.controller;

import com.kylin.cms.entity.Article;
import com.kylin.cms.service.ArticleService;
import com.kylin.common.core.beans.ResultBean;
import com.kylin.common.core.entity.Page;
import com.kylin.common.core.validator.Assert;
import com.kylin.common.log.annotation.Log;
import com.kylin.common.log.enums.BusinessType;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Arrays;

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

	/**
     * 查询文章资讯列表
     */
	@PreAuthorize("@ss.hasPermi('cms:article:list')")
    @GetMapping("/list")
    public ResultBean<Page<Article>> list(Article article)
    {
        // 搜索条件
        article.getQueryWrapper().apply( " t1.category_id = t2.id ")
                    .like(StringUtils.isNotBlank(article.getTitle()), "t1.title", article.getTitle())
                    .eq(StringUtils.isNotBlank(article.getCategoryId()), "t1.category_id", article.getCategoryId())
                    .eq(StringUtils.isNotBlank(article.getIsShow()), "t1.is_show", article.getIsShow())
                    .eq(ObjectUtils.isNotEmpty(article.getShowSort()), "t1.show_sort", article.getShowSort())
                    .eq(StringUtils.isNotBlank(article.getStatus()), "t1.status", article.getStatus())
        ;
        Page<Article> page = new Page<Article>();
        page = articleService.listPage(page,article);

        return ResultBean.onSuccess(page);
    }

	/**
     * 获取文章资讯详细信息
     */
    @PreAuthorize("@ss.hasPermi('cms:article:query')")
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
    @PreAuthorize("@ss.hasPermi('cms:article:add')")
    @Log(title = "文章资讯", businessType = BusinessType.INSERT)
    @PostMapping
    public ResultBean<Object> add(@RequestBody @Valid Article article)
    {
        int count = articleService.save(article);
        return ResultBean.onSuccess();
    }

	/*
     * 修改文章资讯
     */
    @PreAuthorize("@ss.hasPermi('cms:article:edit')")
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
    @PreAuthorize("@ss.hasPermi('cms:article:remove')")
    @Log(title = "文章资讯", businessType = BusinessType.DELETE)
    @DeleteMapping("/{articleIds}")
    public ResultBean<Object> remove(@PathVariable Long[] articleIds)
    {
        Assert.isBlank("请选择需要删除的数据" , articleIds);

        int count = articleService.deleteBatchIds(Arrays.asList(articleIds));
        return ResultBean.onSuccess().put("count", count);
    }



}
