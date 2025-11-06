package com.kylin.cms.mapper;

import com.kylin.cms.entity.Ad;
import com.kylin.cms.entity.Category;
import com.kylin.common.core.mapper.DataMapper;
import com.kylin.common.core.mapper.TreeMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 栏目分类Mapper接口
 * 
 * @author wuhao
 * @version 1.0 - 2023-07-24
 */
@Mapper
public interface CategoryMapper extends TreeMapper<Category>
{
    /**
     * 根据code查询分类
     * @param code 英文标识
     * @return 分类信息
     */
    Category selectByCode(@Param("code") String code);
}
