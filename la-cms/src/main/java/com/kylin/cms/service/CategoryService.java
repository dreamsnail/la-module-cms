package com.kylin.cms.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kylin.cms.common.enums.CmsRedisKeys;
import com.kylin.cms.entity.Category;
import com.kylin.cms.mapper.CategoryMapper;
import com.kylin.common.core.service.impl.TreeServiceImpl;
import com.kylin.common.redis.service.RedisService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 栏目分类业务层
 * 
 * @author wuhao
 * @version 1.0 - 2023-07-24
 */
@Service
public class CategoryService extends TreeServiceImpl<CategoryMapper, Category> {

    @Autowired
    private RedisService redisService;

    /**
     * 从缓存中获取分类列表
     * @return
     * @author wuhao
     * @version 1.0.0 - 2025-10-23
     */
    public List<Category> getCategoryList() {
        List<Category> categoryList = redisService.getCacheList(CmsRedisKeys.CMS_CATEGORY_LIST.key());
        if(categoryList.isEmpty()) {
            categoryList = mapper.selectList(new QueryWrapper<Category>()
                    .eq("status", "0")
                    .orderByAsc("tree_sort"));
            if(!categoryList.isEmpty()) {
                redisService.setCacheList(CmsRedisKeys.CMS_CATEGORY_LIST.key(), categoryList);
            }
        }
        return categoryList;
    }

    /**
     * 根据code查询该分类及其所有子分类
     * @param code 英文标识
     * @return 分类列表
     * @author wuhao
     * @version 1.0.0 - 2025-10-27
     */
    public List<Category> getCategoryListByCode(String code) {
        if (StringUtils.isBlank(code)) {
            return new ArrayList<>();
        }
        
        // 根据code查询分类
        Category category = mapper.selectByCode(code);
        if (category == null) {
            return new ArrayList<>();
        }
        
        // 查询所有启用的分类
        List<Category> allCategories = mapper.selectList(new QueryWrapper<Category>()
                .eq("status", "0")
                .likeRight("parent_ids", category.getParentIds())
                .orderByAsc("tree_sort"));
        
        // 筛选出该分类及其所有子分类
        List<Category> result = new ArrayList<>();

        // 递归查询所有子分类
        findChildCategories(category.getId(), allCategories, result);
        
        return result;
    }

    /**
     * 递归查找子分类
     * @param parentId 父级ID
     * @param allCategories 所有分类
     * @param result 结果集
     */
    private void findChildCategories(Long parentId, List<Category> allCategories, List<Category> result) {
        List<Category> children = allCategories.stream()
                .filter(c -> c.getParentId() != null && c.getParentId().equals(parentId))
                .collect(Collectors.toList());
        
        for (Category child : children) {
            result.add(child);
            findChildCategories(child.getId(), allCategories, result);
        }
    }

    @Override
    public void clearCache() {
        redisService.deleteObject(CmsRedisKeys.CMS_CATEGORY_LIST.key());
    }

}
