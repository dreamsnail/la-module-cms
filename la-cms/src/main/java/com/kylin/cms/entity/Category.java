package com.kylin.cms.entity;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kylin.common.core.entity.DataEntity;
import com.kylin.common.core.entity.TreeEntity;
import lombok.Data;

/**
 * 栏目分类
 * 
 * @author wuhao
 * @version 1.0 - 2023-07-24
 */
@Data
@TableName("cms_category")
public class Category extends TreeEntity<Category>
{
    /** 编号 */
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 分类名称 */
    @Excel(name = "分类名称")
    private String name;

    /** 颜色 */
    @Excel(name = "颜色")
    private String color;

    /** 英文标识 */
    @Excel(name = "英文标识")
    private String code;

    @Override
    public String getLabel() {
        return this.name;
    }
}

