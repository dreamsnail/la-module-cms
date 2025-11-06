package com.kylin.cms.controller;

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
 * 收藏控制层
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

