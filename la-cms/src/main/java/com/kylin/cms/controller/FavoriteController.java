package com.kylin.cms.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.kylin.cms.entity.Favorite;
import com.kylin.cms.service.FavoriteService;
import com.kylin.common.core.beans.ResultBean;
import com.kylin.common.core.entity.Page;
import com.kylin.common.core.validator.Assert;
import com.kylin.common.log.annotation.Log;
import com.kylin.common.log.enums.BusinessType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 收藏控制层（后台管理端——按 userId 查看/管理任意用户的收藏，区别于
 * OpenApiController 里给终端用户自己用的收藏接口）。
 * 4.0：Phase 5 —— 之前这几个端点一个 @SaCheckPermission 都没有，任何登录用户
 * 传任意 userId 就能查看/增删别人的收藏，是一处越权（IDOR）漏洞，跟 F14 当初
 * 发现的"CMS 管理端权限注解缺失"是同一类问题，这里补上。
 *
 * @author wuhao
 * @version 1.0 - 2025-10-28
 */
@RestController
@RequestMapping("/cms/favorite")
public class FavoriteController
{
    @Autowired
    private FavoriteService favoriteService;

    /**
     * 添加收藏
     * 
     * @param userId 用户ID
     * @param targetId 目标ID
     * @param targetType 目标类型：article-文章，expert-专家
     */
    @SaCheckPermission("cms:favorite:add")
    @Log(title = "添加收藏", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    public ResultBean<Object> addFavorite(
            @RequestParam Long userId,
            @RequestParam Long targetId,
            @RequestParam String targetType)
    {
        Assert.isBlank("用户ID不能为空", userId);
        Assert.isBlank("目标ID不能为空", targetId);
        Assert.isBlank("目标类型不能为空", targetType);

        boolean success = favoriteService.addFavorite(userId, targetId, targetType);
        if (success) {
            return ResultBean.onSuccess("收藏成功");
        } else {
            return ResultBean.onFail("已经收藏过了");
        }
    }

    /**
     * 取消收藏
     * 
     * @param userId 用户ID
     * @param targetId 目标ID
     * @param targetType 目标类型：article-文章，expert-专家
     */
    @SaCheckPermission("cms:favorite:remove")
    @Log(title = "取消收藏", businessType = BusinessType.DELETE)
    @DeleteMapping("/remove")
    public ResultBean<Object> removeFavorite(
            @RequestParam Long userId,
            @RequestParam Long targetId,
            @RequestParam String targetType)
    {
        Assert.isBlank("用户ID不能为空", userId);
        Assert.isBlank("目标ID不能为空", targetId);
        Assert.isBlank("目标类型不能为空", targetType);

        boolean success = favoriteService.removeFavorite(userId, targetId, targetType);
        if (success) {
            return ResultBean.onSuccess("取消收藏成功");
        } else {
            return ResultBean.onFail("取消收藏失败");
        }
    }

    /**
     * 检查是否已收藏
     * 
     * @param userId 用户ID
     * @param targetId 目标ID
     * @param targetType 目标类型：article-文章，expert-专家
     */
    @SaCheckPermission("cms:favorite:list")
    @GetMapping("/check")
    public ResultBean<Boolean> checkFavorite(
            @RequestParam Long userId,
            @RequestParam Long targetId,
            @RequestParam String targetType)
    {
        Assert.isBlank("用户ID不能为空", userId);
        Assert.isBlank("目标ID不能为空", targetId);
        Assert.isBlank("目标类型不能为空", targetType);

        boolean isFavorited = favoriteService.isFavorited(userId, targetId, targetType);
        return ResultBean.onSuccess(isFavorited);
    }

    /**
     * 获取收藏数量
     * 
     * @param targetId 目标ID
     * @param targetType 目标类型：article-文章，expert-专家
     */
    @SaCheckPermission("cms:favorite:list")
    @GetMapping("/count")
    public ResultBean<Long> getFavoriteCount(
            @RequestParam Long targetId,
            @RequestParam String targetType)
    {
        Assert.isBlank("目标ID不能为空", targetId);
        Assert.isBlank("目标类型不能为空", targetType);

        Long count = favoriteService.getFavoriteCount(targetId, targetType);
        return ResultBean.onSuccess(count);
    }

    /**
     * 获取用户收藏列表（包含完整目标数据）
     * 
     * @param userId 用户ID
     * @param targetType 目标类型：article-文章，expert-专家（可选）
     */
    @SaCheckPermission("cms:favorite:list")
    @GetMapping("/list")
    public ResultBean<Page<Favorite>> getUserFavorites(
            @RequestParam Long userId,
            @RequestParam(required = false) String targetType)
    {
        Assert.isBlank("用户ID不能为空", userId);

        Page<Favorite> page = new Page<Favorite>();
        page = favoriteService.getUserFavoritesWithData(userId, targetType, page);
        return ResultBean.onSuccess(page);
    }
}

