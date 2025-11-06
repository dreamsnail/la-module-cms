package com.kylin.cms.controller;

import com.kylin.cms.entity.Ad;
import com.kylin.cms.service.AdService;
import com.kylin.common.core.beans.ResultBean;
import com.kylin.common.core.entity.Page;
import com.kylin.common.core.validator.Assert;
import com.kylin.common.log.annotation.Log;
import com.kylin.common.log.enums.BusinessType;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Arrays;

/**
 * 广告位管理控制层
 * 
 * @author wuhao
 * @version 1.0 - 2023-07-24
 */
@RestController
@RequestMapping("/cms/ad")
public class AdController
{
    @Autowired
    private AdService adService;

	/**
     * 查询广告位管理列表
     */
//	@PreAuthorize("@ss.hasPermi('cms:ad:list')")
    @GetMapping("/list")
    public ResultBean<Page<Ad>> list(Ad ad)
    {
        // 搜索条件
        ad.getQueryWrapper()
                    .like(StringUtils.isNotBlank(ad.getTitle()), "title", ad.getTitle())
                    .eq(StringUtils.isNotBlank(ad.getPosition()), "position", ad.getPosition())
                    .eq(StringUtils.isNotBlank(ad.getStatus()), "status", ad.getStatus())
        ;
        Page<Ad> page = new Page<Ad>();
        page = adService.listPage(page,ad);

        return ResultBean.onSuccess(page);
    }

	/**
     * 获取广告位管理详细信息
     */
//    @PreAuthorize("@ss.hasPermi('cms:ad:query')")
    @GetMapping(value = "/{adId}")
    public ResultBean<Ad> getInfo(@PathVariable Long adId)
    {
        // 非空校验
        Assert.isBlank("查询编号不能为空", adId);
        Ad ad = adService.getById(adId);
        return ResultBean.onSuccess(ad);
    }

	/**
     * 新增广告位管理
     */
//    @PreAuthorize("@ss.hasPermi('cms:ad:add')")
    @Log(title = "广告位管理", businessType = BusinessType.INSERT)
    @PostMapping
    public ResultBean<Object> add(@RequestBody @Valid Ad ad)
    {
        int count = adService.save(ad);
        return ResultBean.onSuccess();
    }

	/*
     * 修改广告位管理
     */
//    @PreAuthorize("@ss.hasPermi('cms:ad:edit')")
    @Log(title = "广告位管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public ResultBean<Object> edit(@RequestBody @Valid Ad ad)
    {
        int count = adService.save(ad);
        return ResultBean.onSuccess();
    }

	/**
     * 删除广告位管理
     */
//    @PreAuthorize("@ss.hasPermi('cms:ad:remove')")
    @Log(title = "广告位管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{adIds}")
    public ResultBean<Object> remove(@PathVariable Long[] adIds)
    {
        Assert.isBlank("请选择需要删除的数据" , adIds);

        int count = adService.deleteBatchIds(Arrays.asList(adIds));
        return ResultBean.onSuccess().put("count", count);
    }

}
