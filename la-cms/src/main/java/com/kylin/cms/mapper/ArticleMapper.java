package com.kylin.cms.mapper;

import com.kylin.cms.entity.Article;
import com.kylin.common.core.mapper.DataMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 文章资讯Mapper接口
 * 
 * @author wuhao
 * @version 1.0 - 2023-07-24
 */
@Mapper
public interface ArticleMapper extends DataMapper<Article>
{

}
