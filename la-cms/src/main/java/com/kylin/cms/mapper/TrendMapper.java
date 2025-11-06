package com.kylin.cms.mapper;

import com.kylin.cms.entity.Trend;
import com.kylin.common.core.mapper.DataMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 系统动态信息Mapper接口
 * 
 * @author wuhao
 * @version 1.0 - 2025-11-02
 */
@Mapper
public interface TrendMapper extends DataMapper<Trend>
{
    /**
     * 根据动态类型查询动态列表
     * @param type 动态类型
     * @return 动态列表
     */
    List<Trend> selectByType(@Param("type") String type);

    /**
     * 查询最新动态列表
     * @param limit 限制数量
     * @return 动态列表
     */
    List<Trend> selectLatestList(@Param("limit") Integer limit);

}
