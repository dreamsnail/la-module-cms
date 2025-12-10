package com.kylin.cms.entity;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kylin.common.core.entity.DataEntity;
import lombok.Data;

/**
 * 功能模块对象
 * 
 * @author wuhao
 * @version 1.0 - 2025-10-23
 */
@Data
@TableName("cms_module")
public class Module extends DataEntity<Module>
{

    /** 编号 */
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 模块名称 */
    @Excel(name = "模块名称")
    private String name;

    /** 副标题 */
    @Excel(name = "副标题")
    private String subtitle;

    /** 模块类型 */
    @Excel(name = "模块类型")
    private String type;

    /** 图标 */
    @Excel(name = "图标")
    private String icon;

    /** 背景色 */
    @Excel(name = "背景色")
    private String bgColor;

    /** 模块位置 */
    @Excel(name = "模块位置")
    private String position;

    /** 功能链接地址 */
    @Excel(name = "功能链接地址")
    private String linkUrl;
    
    /**
     * 跳转类型：app小程序；web-浏览器；thrid-app: 三方小程序
     */
    private String linkType;
    
    /** 第三方小程序appid */
    private String appid;

    /** 排序 */
    @Excel(name = "排序")
    private Long showSort;

    /** 是否显示：0否，1是 */
    @Excel(name = "是否显示：0否，1是")
    private String isShow;

}

