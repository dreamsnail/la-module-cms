package com.kylin.cms.controller;

import com.kylin.cms.entity.Category;
import cn.dev33.satoken.annotation.SaCheckPermission;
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

import jakarta.validation.Valid;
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
    @SaCheckPermission("cms:category:list")
    @GetMapping("/list")
    public ResultBean<Page<Category>> list(Category category)
    {
        // 搜索条件
        category.getQueryWrapper()
                .like(StringUtils.isNotBlank(category.getName()), "name", category.getName())
                .eq(category.getStatus() != null, "status", category.getStatus())
        ;
        List<Category> list = categoryService.list(category);
        List<Category> categoryList = categoryService.convertChildList(list, Category.ROOT_CODE);

        // 4.0：F6 —— 这里塞进 Page 的其实是完整的树形数据，不是真正按页切片的结果
        // （对树做基于行数的分页切片会切断父子关系）。之前硬编码 size=100，一旦分类数超过
        // 100，size/total 就会让前端分页组件以为存在"第二页"，而后端根本不识别 current 参数，
        // 点下一页只会拿到一模一样的全量数据。这里让 size 始终等于实际记录数，保证只有一页，
        // 从根源上避免这个假分页的陷阱；真正干净的做法是像 treeSelect() 一样直接返回 List，
        // 但那样要同步改前端 useTable 的调用方式，留给 Phase 5 前端联调时一起做。
        Page<Category> page = new Page<>();
        page.setRecords(categoryList);
        page.setSize(Math.max(categoryList.size(), 1)); // 避免空列表时 size=0 导致前端分页组件除零
        page.setTotal(categoryList.size());
        return ResultBean.onSuccess(page);
    }

    /**
     * 根据code查询该分类及其所有子分类
     */
    @SaCheckPermission("cms:category:list")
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
    @SaCheckPermission("cms:category:list")
    @GetMapping("/tree")
    public ResultBean<List<Category>> treeSelect(Category category)
    {
        // 搜索条件
        category.getQueryWrapper()
                .like(StringUtils.isNotBlank(category.getName()), "name", category.getName())
                .eq(category.getStatus() != null, "status", category.getStatus())
        ;
        List<Category> list = categoryService.list(category);
        List<Category> categoryList = categoryService.convertChildList(list, Category.ROOT_CODE);
        return ResultBean.onSuccess(categoryList);
    }

    /**
     * 获取栏目分类详细信息
     */
    @SaCheckPermission("cms:category:query")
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
    @SaCheckPermission("cms:category:add")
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
    @SaCheckPermission("cms:category:edit")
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
    @SaCheckPermission("cms:category:remove")
    @Log(title = "栏目分类", businessType = BusinessType.DELETE)
    @DeleteMapping("/{categoryId}")
    public ResultBean<Object> remove(@PathVariable Long categoryId)
    {
        Assert.isBlank("请选择需要删除的数据" , categoryId);

        categoryService.delete(categoryId);
        return ResultBean.onSuccess();
    }





}
