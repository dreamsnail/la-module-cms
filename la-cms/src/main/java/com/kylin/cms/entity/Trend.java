package com.kylin.cms.entity;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.kylin.common.core.entity.DataEntity;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 系统动态信息对象
 * 
 * @author wuhao
 * @version 1.0 - 2025-11-02
 */
@Data
@TableName("cms_trend")
public class Trend extends DataEntity<Trend>
{

    /** 编号 */
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 动态内容 */
    @Excel(name = "动态内容")
    private String content;

    /** 动态类型：register-用户注册，article-文章发布，expert-专家入驻，service-服务发布，system-系统通知，other-其他 */
    @Excel(name = "动态类型")
    private String type;

    /** 动态类型名称 */
    @TableField(exist = false)
    private String typeName;

    /** 动态图标 */
    @Excel(name = "动态图标")
    private String icon;

    /** 动态颜色 */
    @Excel(name = "动态颜色")
    private String color;

    /** 是否显示：0否，1是 */
    @Excel(name = "是否显示：0否，1是")
    private String isShow;

    /** 排序，数值越大越靠前 */
    @Excel(name = "排序")
    private Long showSort;

}
