package com.kylin.cms.controller;

import com.kylin.cms.entity.Category;
import com.kylin.cms.service.CategoryService;
import com.kylin.common.core.beans.ResultBean;
import com.kylin.common.core.entity.Page;
import com.kylin.common.core.security.SecurityUtils;
import com.kylin.common.core.validator.Assert;
import com.kylin.common.core.validator.BeanValidator;
import com.kylin.common.log.annotation.Log;
import com.kylin.common.log.enums.BusinessType;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
 * 栏目分类控制层
 *
 * @author wuhao
 * @version 1.0 - 2024-12-12
 */
@RestController
@RequestMapping("/cms/category")
public class CategoryController
{
    @Autowired
    private CategoryService categoryService;

    /**
     * 查询栏目分类列表
     */
//    @PreAuthorize("@ss.hasPermi('cms:category:list')")
    @GetMapping("/list")
    public ResultBean<Page<Category>> list(Category category)
    {
        // 搜索条件
        category.getQueryWrapper()
                .like(StringUtils.isNotBlank(category.getName()), "name", category.getName())
                .eq(StringUtils.isNotBlank(category.getStatus()), "status", category.getStatus())
        ;
        List<Category> list = categoryService.list(category);
        List<Category> categoryList = categoryService.convertChildList(list, Category.ROOT_CODE);

        Page<Category> page = new Page<>();
        page.setRecords(categoryList);
        page.setSize(100);
        page.setTotal(categoryList.size());
        return ResultBean.onSuccess(page);
    }

    /**
     * 根据code查询该分类及其所有子分类
     */
//    @PreAuthorize("@ss.hasPermi('cms:category:list')")
    @GetMapping("/listByCode/{code}")
    public ResultBean<List<Category>> listByCode(@PathVariable String code)
    {
        Assert.isBlank("查询code不能为空", code);
        List<Category> list = categoryService.getCategoryListByCode(code);
        return ResultBean.onSuccess(list);
    }

    @GetMapping("/code/{code}")
    public ResultBean<Category> getByCode(@PathVariable  String code) {
        Category category = categoryService.getBaseMapper().selectByCode(code);
        return ResultBean.onSuccess(category);
    }

    /**
     * 获取栏目分类下拉树列表
     */
//    @PreAuthorize("@ss.hasPermi('cms:category:list')")
    @GetMapping("/tree")
    public ResultBean<List<Category>> treeSelect(Category category)
    {
        // 搜索条件
        category.getQueryWrapper()
                .like(StringUtils.isNotBlank(category.getName()), "name", category.getName())
                .eq(StringUtils.isNotBlank(category.getStatus()), "status", category.getStatus())
        ;
        List<Category> list = categoryService.list(category);
        List<Category> categoryList = categoryService.convertChildList(list, Category.ROOT_CODE);
        return ResultBean.onSuccess(categoryList);
    }

    /**
     * 获取栏目分类详细信息
     */
//    @PreAuthorize("@ss.hasPermi('cms:category:query')")
    @GetMapping(value = "/{categoryId}")
    public ResultBean<Category> getInfo(@PathVariable Long categoryId)
    {
        // 非空校验
        Assert.isBlank("查询编号不能为空", categoryId);
        Category category = categoryService.getById(categoryId);
        return ResultBean.onSuccess(category);
    }

    /**
     * 新增栏目分类
     */
//    @PreAuthorize("@ss.hasPermi('cms:category:add')")
    @Log(title = "栏目分类", businessType = BusinessType.INSERT)
    @PostMapping
    public ResultBean<Object> add(@RequestBody @Valid Category category)
    {
        // 参数校验
        BeanValidator.validate(category);
        int count = categoryService.save(category);
        return ResultBean.onSuccess();
    }

    /*
     * 修改栏目分类
     */
//    @PreAuthorize("@ss.hasPermi('cms:category:edit')")
    @Log(title = "栏目分类", businessType = BusinessType.UPDATE)
    @PutMapping
    public ResultBean<Object> edit(@RequestBody @Valid Category category)
    {
        // 参数校验
        BeanValidator.validate(category);
        int count = categoryService.save(category);
        return ResultBean.onSuccess();
    }

    /**
     * 删除栏目分类
     */
//    @PreAuthorize("@ss.hasPermi('cms:category:remove')")
    @Log(title = "栏目分类", businessType = BusinessType.DELETE)
    @DeleteMapping("/{categoryId}")
    public ResultBean<Object> remove(@PathVariable Long categoryId)
    {
        Assert.isBlank("请选择需要删除的数据" , categoryId);

        categoryService.delete(categoryId);
        return ResultBean.onSuccess();
    }





}
