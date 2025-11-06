package com.kylin.cms.controller;

import com.kylin.cms.entity.Module;
import com.kylin.cms.service.ModuleService;
import com.kylin.common.core.beans.ResultBean;
import com.kylin.common.core.entity.Page;
import com.kylin.common.core.validator.Assert;
import com.kylin.common.log.annotation.Log;
import com.kylin.common.log.enums.BusinessType;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Arrays;

/**
 * 功能模块控制层
 * 
 * @author wuhao
 * @version 1.0 - 2025-10-23
 */
@RestController
@RequestMapping("/cms/module")
public class ModuleController
{
    @Autowired
    private ModuleService moduleService;

	/**
     * 查询功能模块列表
     */
//	("@ss.hasPermi('cms:module:list')")
    @GetMapping("/list")
    public ResultBean<Page<Module>> list(Module module)
    {
        // 搜索条件
        module.getQueryWrapper()
                    .like(StringUtils.isNotBlank(module.getName()), "name", module.getName())
                    .eq(StringUtils.isNotBlank(module.getType()), "type", module.getType())
                    .eq(StringUtils.isNotBlank(module.getPosition()), "position", module.getPosition())
                    .eq(StringUtils.isNotBlank(module.getIsShow()), "is_show", module.getIsShow())
                    .eq(ObjectUtils.isNotEmpty(module.getShowSort()), "show_sort", module.getShowSort())
                    .eq(StringUtils.isNotBlank(module.getStatus()), "status", module.getStatus())
                    .orderByAsc("show_sort")
        ;
        Page<Module> page = new Page<Module>();
        page = moduleService.listPage(page, module);

        return ResultBean.onSuccess(page);
    }

	/**
     * 获取功能模块详细信息
     */
//    @PreAuthorize("@ss.hasPermi('cms:module:query')")
    @GetMapping(value = "/{moduleId}")
    public ResultBean<Module> getInfo(@PathVariable Long moduleId)
    {
        // 非空校验
        Assert.isBlank("查询编号不能为空", moduleId);
        Module module = moduleService.getById(moduleId);
        return ResultBean.onSuccess(module);
    }

	/**
     * 新增功能模块
     */
//    @PreAuthorize("@ss.hasPermi('cms:module:add')")
    @Log(title = "功能模块", businessType = BusinessType.INSERT)
    @PostMapping
    public ResultBean<Object> add(@RequestBody @Valid Module module)
    {
        int count = moduleService.save(module);
        return ResultBean.onSuccess();
    }

	/*
     * 修改功能模块
     */
//    @PreAuthorize("@ss.hasPermi('cms:module:edit')")
    @Log(title = "功能模块", businessType = BusinessType.UPDATE)
    @PutMapping
    public ResultBean<Object> edit(@RequestBody @Valid Module module)
    {
        int count = moduleService.save(module);
        return ResultBean.onSuccess();
    }

	/**
     * 删除功能模块
     */
//    @PreAuthorize("@ss.hasPermi('cms:module:remove')")
    @Log(title = "功能模块", businessType = BusinessType.DELETE)
    @DeleteMapping("/{moduleIds}")
    public ResultBean<Object> remove(@PathVariable Long[] moduleIds)
    {
        Assert.isBlank("请选择需要删除的数据" , moduleIds);

        int count = moduleService.deleteBatchIds(Arrays.asList(moduleIds));
        return ResultBean.onSuccess().put("count", count);
    }



}

