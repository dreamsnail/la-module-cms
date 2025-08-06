package com.kylin.cms.mapper;

import com.kylin.cms.entity.Ad;
import com.kylin.cms.entity.Category;
import com.kylin.common.core.mapper.DataMapper;
import com.kylin.common.core.mapper.TreeMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 栏目分类Mapper接口
 * 
 * @author wuhao
 * @version 1.0 - 2023-07-24
 */
@Mapper
public interface CategoryMapper extends TreeMapper<Category>
{

}
