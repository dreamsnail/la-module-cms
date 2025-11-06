package com.kylin.cms.entity;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kylin.common.core.entity.DataEntity;
import lombok.Data;

/**
 * 服务详情对象
 * 
 * @author wuhao
 * @version 1.0 - 2025-10-27
 */
@Data
@TableName("cms_service_detail")
public class ServiceDetail extends DataEntity<ServiceDetail>
{

    /** 编号 */
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 服务名称 */
    @Excel(name = "服务名称")
    private String name;

    /** 图标 */
    @Excel(name = "图标")
    private String icon;

    /** 副标题 */
    @Excel(name = "副标题")
    private String subtitle;

    /** 封面图片 */
    @Excel(name = "封面图片")
    private String cover;

    /** 封面图片文件ID */
    private String coverFileId;

    /** 服务描述 */
    @Excel(name = "服务描述")
    private String description;

    /** 主题颜色 */
    @Excel(name = "主题颜色")
    private String themeColor;

    /** 服务内容，json数组 */
    @Excel(name = "服务内容")
    private String contents;

    /** 服务优势，json数组 */
    @Excel(name = "服务优势")
    private String advantages;

    /** 排序 */
    @Excel(name = "排序")
    private Long showSort;

    /** 是否显示：0否，1是 */
    @Excel(name = "是否显示")
    private String isShow;

    /** 是否推荐到首页 */
    private String isHome;

}

