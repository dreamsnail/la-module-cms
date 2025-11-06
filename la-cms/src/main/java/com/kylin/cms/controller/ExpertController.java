package com.kylin.cms.controller;

import com.kylin.cms.entity.Expert;
import com.kylin.cms.service.ExpertService;
import com.kylin.common.core.beans.ResultBean;
import com.kylin.common.core.entity.Page;
import com.kylin.common.core.validator.Assert;
import com.kylin.common.core.validator.BeanValidator;
import com.kylin.common.log.annotation.Log;
import com.kylin.common.log.enums.BusinessType;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

/**
 * 专家管理控制层
 *
 * @author wuhao
 * @version 1.0 - 2025-10-24
 */
@RestController
@RequestMapping("/cms/expert")
public class ExpertController
{
    @Autowired
    private ExpertService expertService;

    /**
     * 查询专家管理列表
     */
//    @PreAuthorize("@ss.hasPermi('cms:expert:list')")
    @GetMapping("/list")
    public ResultBean<Page<Expert>> list(Expert expert)
    {
        // 搜索条件
        expert.getQueryWrapper()
                .like(StringUtils.isNotBlank(expert.getName()), "name", expert.getName())
                .eq(StringUtils.isNotBlank(expert.getOrganization()), "organization", expert.getOrganization())
                .eq(StringUtils.isNotBlank(expert.getLevel()), "level", expert.getLevel())
                .eq(StringUtils.isNotBlank(expert.getIsShow()), "is_show", expert.getIsShow())
                .eq(StringUtils.isNotBlank(expert.getIsHome()), "is_home", expert.getIsHome())
                .eq(StringUtils.isNotBlank(expert.getStatus()), "status", expert.getStatus())
                .orderByAsc("show_sort")
        ;
        Page<Expert> page = new Page<Expert>();
        page = expertService.listPage(page,expert);
        return ResultBean.onSuccess(page);
    }

    /**
     * 获取专家管理详细信息
     */
//    @PreAuthorize("@ss.hasPermi('cms:expert:query')")
    @GetMapping(value = "/{expertId}")
    public ResultBean<Expert> getInfo(@PathVariable Long expertId)
    {
        // 非空校验
        Assert.isBlank("查询编号不能为空", expertId);
        Expert expert = expertService.getById(expertId);
        return ResultBean.onSuccess(expert);
    }

    /**
     * 新增专家管理
     */
//    @PreAuthorize("@ss.hasPermi('cms:expert:add')")
    @Log(title = "专家管理", businessType = BusinessType.INSERT)
    @PostMapping
    public ResultBean<Object> add(@RequestBody @Valid Expert expert)
    {
        // 参数校验
        BeanValidator.validate(expert);
        int count = expertService.save(expert);
        return ResultBean.onSuccess();
    }

    /**
     * 修改专家管理
     */
//    @PreAuthorize("@ss.hasPermi('cms:expert:edit')")
    @Log(title = "专家管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public ResultBean<Object> edit(@RequestBody @Valid Expert expert)
    {
        // 参数校验
        BeanValidator.validate(expert);
        int count = expertService.save(expert);
        return ResultBean.onSuccess();
    }

    /**
     * 删除专家管理
     */
//    @PreAuthorize("@ss.hasPermi('cms:expert:remove')")
    @Log(title = "专家管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{expertId}")
    public ResultBean<Object> remove(@PathVariable Long expertId)
    {
        Assert.isBlank("请选择需要删除的数据" , expertId);
        expertService.delete(expertId);
        return ResultBean.onSuccess();
    }

}
