package com.kylin.cms.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.kylin.cms.entity.Trend;
import com.kylin.cms.service.TrendService;
import com.kylin.common.core.beans.ResultBean;
import com.kylin.common.core.entity.Page;
import com.kylin.common.core.validator.Assert;
import com.kylin.common.log.annotation.Log;
import com.kylin.common.log.enums.BusinessType;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.Arrays;
import java.util.List;

/**
 * 系统动态信息控制层
 * 
 * @author wuhao
 * @version 1.0 - 2025-11-02
 */
@RestController
@RequestMapping("/cms/trend")
public class TrendController
{
    @Autowired
    private TrendService trendService;

    /**
     * 查询系统动态列表
     */
    @SaCheckPermission("cms:trend:list")
    @GetMapping("/list")
    public ResultBean<Page<Trend>> list(Trend trend)
    {
        // 搜索条件
        trend.getQueryWrapper()
                .like(StringUtils.isNotBlank(trend.getContent()), "content", trend.getContent())
                .eq(StringUtils.isNotBlank(trend.getType()), "type", trend.getType())
                .eq(StringUtils.isNotBlank(trend.getIsShow()), "is_show", trend.getIsShow())
                .eq(trend.getStatus() != null, "status", trend.getStatus())
                .orderByDesc("show_sort")
        ;
        
        Page<Trend> page = new Page<Trend>();
        page = trendService.listPage(page, trend);

        return ResultBean.onSuccess(page);
    }

    /**
     * 根据动态类型查询动态列表
     */
    @SaCheckPermission("cms:trend:list")
    @GetMapping("/listByType")
    public ResultBean<List<Trend>> listByType(@RequestParam(required = false) String type)
    {
        List<Trend> trends = trendService.getByType(type);
        return ResultBean.onSuccess(trends);
    }



    /**
     * 获取系统动态详细信息
     */
    @SaCheckPermission("cms:trend:query")
    @GetMapping(value = "/{trendId}")
    public ResultBean<Trend> getInfo(@PathVariable Long trendId)
    {
        // 非空校验
        Assert.isBlank("查询编号不能为空", trendId);
        Trend trend = trendService.getById(trendId);
        return ResultBean.onSuccess(trend);
    }

    /**
     * 新增系统动态
     */
    @SaCheckPermission("cms:trend:add")
    @Log(title = "系统动态", businessType = BusinessType.INSERT)
    @PostMapping
    public ResultBean<Object> add(@RequestBody @Valid Trend trend)
    {
        int count = trendService.save(trend);
        return ResultBean.onSuccess();
    }

    /**
     * 修改系统动态
     */
    @SaCheckPermission("cms:trend:edit")
    @Log(title = "系统动态", businessType = BusinessType.UPDATE)
    @PutMapping
    public ResultBean<Object> edit(@RequestBody @Valid Trend trend)
    {
        int count = trendService.save(trend);
        return ResultBean.onSuccess();
    }

    /**
     * 删除系统动态
     */
    @SaCheckPermission("cms:trend:remove")
    @Log(title = "系统动态", businessType = BusinessType.DELETE)
    @DeleteMapping("/{trendIds}")
    public ResultBean<Object> remove(@PathVariable Long[] trendIds)
    {
        Assert.isBlank("请选择需要删除的数据", trendIds);

        int count = trendService.deleteBatchIds(Arrays.asList(trendIds));
        return ResultBean.onSuccess().put("count", count);
    }
}
