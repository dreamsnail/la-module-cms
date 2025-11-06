package com.kylin.cms.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.kylin.cms.entity.Favorite;
import org.apache.ibatis.annotations.Param;

/**
 * 收藏Mapper接口
 * 
 * @author wuhao
 * @version 1.0 - 2025-10-28
 */
public interface FavoriteMapper extends BaseMapper<Favorite>
{
    /**
     * 查询收藏数量
     * 
     * @param targetId 目标ID
     * @param targetType 目标类型
     * @return 收藏数量
     */
    Long countByTarget(@Param("targetId") Long targetId, @Param("targetType") String targetType);

    /**
     * 检查用户是否已收藏
     * 
     * @param userId 用户ID
     * @param targetId 目标ID
     * @param targetType 目标类型
     * @return 收藏记录数
     */
    Long checkFavorite(@Param("userId") Long userId, @Param("targetId") Long targetId, @Param("targetType") String targetType);
}

