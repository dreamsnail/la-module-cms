package com.kylin.cms.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.kylin.cms.entity.Article;
import com.kylin.cms.entity.Expert;
import com.kylin.cms.entity.Favorite;
import com.kylin.cms.mapper.FavoriteMapper;
import com.kylin.common.core.entity.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 收藏Service业务层处理
 * 
 * @author wuhao
 * @version 1.0 - 2025-10-28
 */
@Service
public class FavoriteService extends ServiceImpl<FavoriteMapper, Favorite>
{
    @Autowired
    private ArticleService articleService;

    @Autowired
    private ExpertService expertService;

    /**
     * 添加收藏
     * 
     * @param userId 用户ID
     * @param targetId 目标ID
     * @param targetType 目标类型
     * @return 是否成功
     */
    @Transactional(rollbackFor = Exception.class)
    public boolean addFavorite(Long userId, Long targetId, String targetType)
    {
        // 检查是否已收藏
        Long count = baseMapper.checkFavorite(userId, targetId, targetType);
        if (count > 0) {
            return false; // 已经收藏过了
        }

        Favorite favorite = new Favorite();
        favorite.setUserId(userId);
        favorite.setTargetId(targetId);
        favorite.setTargetType(targetType);
        favorite.setCreateTime(new Date());

        // 4.0：F15 —— 上面的查重和这里的插入之间存在竞态窗口，并发重复收藏时
        // DB 的 uk_user_target 唯一键会兜底拦住，但之前没有捕获这个异常，
        // 会把 DuplicateKeyException 原样抛给调用方。这里转换成和"已经收藏过了"
        // 同样的幂等返回，而不是让并发请求里晚到的那个报错。
        try {
            return this.save(favorite);
        } catch (DuplicateKeyException e) {
            return false;
        }
    }

    /**
     * 取消收藏
     * 
     * @param userId 用户ID
     * @param targetId 目标ID
     * @param targetType 目标类型
     * @return 是否成功
     */
    @Transactional(rollbackFor = Exception.class)
    public boolean removeFavorite(Long userId, Long targetId, String targetType)
    {
        LambdaQueryWrapper<Favorite> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Favorite::getUserId, userId)
               .eq(Favorite::getTargetId, targetId)
               .eq(Favorite::getTargetType, targetType);
        
        return this.remove(wrapper);
    }

    /**
     * 检查是否已收藏
     * 
     * @param userId 用户ID
     * @param targetId 目标ID
     * @param targetType 目标类型
     * @return 是否已收藏
     */
    public boolean isFavorited(Long userId, Long targetId, String targetType)
    {
        Long count = baseMapper.checkFavorite(userId, targetId, targetType);
        return count > 0;
    }

    /**
     * 获取收藏数量
     * 
     * @param targetId 目标ID
     * @param targetType 目标类型
     * @return 收藏数量
     */
    public Long getFavoriteCount(Long targetId, String targetType)
    {
        return baseMapper.countByTarget(targetId, targetType);
    }

    /**
     * 获取用户收藏列表（只返回收藏记录）
     * 
     * @param userId 用户ID
     * @param targetType 目标类型
     * @param page 分页对象
     * @return 收藏列表
     */
    public Page<Favorite> getUserFavorites(Long userId, String targetType, Page<Favorite> page)
    {
        LambdaQueryWrapper<Favorite> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Favorite::getUserId, userId)
               .eq(targetType != null, Favorite::getTargetType, targetType)
               .orderByDesc(Favorite::getCreateTime);
        
        return (Page<Favorite>) this.page(page, wrapper);
    }

    /**
     * 获取用户收藏列表（包含完整目标数据）
     * 
     * @param userId 用户ID
     * @param targetType 目标类型
     * @param page 分页对象
     * @return 收藏VO列表
     */
    public Page<Favorite> getUserFavoritesWithData(Long userId, String targetType, Page<Favorite> page)
    {
        // 先查询收藏记录
        LambdaQueryWrapper<Favorite> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Favorite::getUserId, userId)
               .eq(targetType != null, Favorite::getTargetType, targetType)
               .orderByDesc(Favorite::getCreateTime);

        page = this.page(page, wrapper);


        List<Long> collect = page.getRecords().stream().map(Favorite::getTargetId).collect(Collectors.toList());
        if(!collect.isEmpty()) {
            if ("article".equals(targetType)) {
                List<Article> list = articleService.list(new LambdaQueryWrapper<Article>()
                        .in(Article::getId, collect)
                );
                page.getRecords().forEach(favorite -> {
                    favorite.setTargetData(list.stream().filter(article -> article.getId().equals(favorite.getTargetId())).findFirst().orElse(null));
                });
            } else if ("expert".equals(targetType)) {
                List<Expert> list = expertService.list(new LambdaQueryWrapper<Expert>()
                        .in(Expert::getId, collect)
                );
                page.getRecords().forEach(favorite -> {
                    favorite.setTargetData(list.stream().filter(expert -> expert.getId().equals(favorite.getTargetId())).findFirst().orElse(null));
                });
            }
        }
        return page;
    }
}

