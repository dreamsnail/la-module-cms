package com.kylin.cms.service;

import com.kylin.cms.entity.Category;
import com.kylin.cms.mapper.CategoryMapper;
import com.kylin.common.core.service.impl.TreeServiceImpl;
import org.springframework.stereotype.Service;

/**
 * 栏目分类业务层
 * 
 * @author wuhao
 * @version 1.0 - 2023-07-24
 */
@Service
public class CategoryService extends TreeServiceImpl<CategoryMapper, Category> {

}
