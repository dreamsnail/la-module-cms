package com.kylin.cms.controller;

import com.kylin.cms.entity.ServiceDetail;
import cn.dev33.satoken.annotation.SaCheckPermission;
import com.kylin.cms.service.ServiceDetailService;
import com.kylin.cms.service.TrendService;
import com.kylin.common.core.beans.ResultBean;
import com.kylin.common.core.entity.Page;
import com.kylin.common.core.security.SecurityUtils;
import com.kylin.common.core.security.domain.LoginUser;
import com.kylin.common.core.validator.Assert;
import com.kylin.common.core.validator.BeanValidator;
import com.kylin.common.log.annotation.Log;
import com.kylin.common.log.enums.BusinessType;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

/**
 * 服务详情控制层
 *
 * @author wuhao
 * @version 1.0 - 2025-10-27
 */
@RestController
@RequestMapping("/cms/service")
public class ServiceDetailController
{
    @Autowired
    private ServiceDetailService serviceDetailService;

    @Autowired
    private TrendService trendService;

    /**
     * 查询服务详情列表
     */
    @SaCheckPermission("cms:serviceDetail:list")
    @GetMapping("/list")
    public ResultBean<Page<ServiceDetail>> list(ServiceDetail serviceDetail)
    {
        // 搜索条件
        serviceDetail.getQueryWrapper()
                .like(StringUtils.isNotBlank(serviceDetail.getName()), "name", serviceDetail.getName())
                .eq(StringUtils.isNotBlank(serviceDetail.getIsShow()), "is_show", serviceDetail.getIsShow())
                .eq(StringUtils.isNotBlank(serviceDetail.getIsHome()), "is_home", serviceDetail.getIsHome())
                .eq(serviceDetail.getStatus() != null, "status", serviceDetail.getStatus())
                .orderByAsc("show_sort")
        ;
        Page<ServiceDetail> page = new Page<ServiceDetail>();
        page = serviceDetailService.listPage(page,serviceDetail);
        return ResultBean.onSuccess(page);
    }

    /**
     * 获取服务详情详细信息
     */
    @SaCheckPermission("cms:serviceDetail:query")
    @GetMapping(value = "/{serviceDetailId}")
    public ResultBean<ServiceDetail> getInfo(@PathVariable Long serviceDetailId)
    {
        // 非空校验
        Assert.isBlank("查询编号不能为空", serviceDetailId);
        ServiceDetail serviceDetail = serviceDetailService.getById(serviceDetailId);
        return ResultBean.onSuccess(serviceDetail);
    }

    /**
     * 新增服务详情
     */
    @SaCheckPermission("cms:serviceDetail:add")
    @Log(title = "服务详情", businessType = BusinessType.INSERT)
    @PostMapping
    public ResultBean<Object> add(@RequestBody @Valid ServiceDetail serviceDetail)
    {
        // 参数校验
        BeanValidator.validate(serviceDetail);
        int count = serviceDetailService.save(serviceDetail);
        // 4.0：F8 —— 接上服务发布这个真实触发点
        LoginUser loginUser = SecurityUtils.getLoginUser();
        trendService.createServiceTrend(loginUser != null ? loginUser.getNickName() : "系统", serviceDetail.getName());
        return ResultBean.onSuccess();
    }

    /**
     * 修改服务详情
     */
    @SaCheckPermission("cms:serviceDetail:edit")
    @Log(title = "服务详情", businessType = BusinessType.UPDATE)
    @PutMapping
    public ResultBean<Object> edit(@RequestBody @Valid ServiceDetail serviceDetail)
    {
        // 参数校验
        BeanValidator.validate(serviceDetail);
        int count = serviceDetailService.save(serviceDetail);
        return ResultBean.onSuccess();
    }

    /**
     * 删除服务详情
     */
    @SaCheckPermission("cms:serviceDetail:remove")
    @Log(title = "服务详情", businessType = BusinessType.DELETE)
    @DeleteMapping("/{serviceDetailId}")
    public ResultBean<Object> remove(@PathVariable Long serviceDetailId)
    {
        Assert.isBlank("请选择需要删除的数据" , serviceDetailId);
        serviceDetailService.delete(serviceDetailId);
        return ResultBean.onSuccess();
    }

}

