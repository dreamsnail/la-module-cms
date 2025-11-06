package com.kylin.cms.mapper;

import com.kylin.cms.entity.Article;
import com.kylin.common.core.mapper.DataMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 文章资讯Mapper接口
 * 
 * @author wuhao
 * @version 1.0 - 2023-07-24
 */
@Mapper
public interface ArticleMapper extends DataMapper<Article>
{
    /**
     * 根据父类ID查询所有子分类下的文章
     * @param parentId 父类ID
     * @return 文章列表
     */
    List<Article> selectByParentId(@Param("parentId") Long parentId);

    /**
     * 根据分类ID及其子分类查询文章（包含分类信息）
     * @param categoryId 分类ID
     * @return 文章列表
     */
    List<Article> selectByCategoryAndChildren(@Param("categoryId") String categoryId);

}
