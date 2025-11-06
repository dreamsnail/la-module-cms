package com.kylin.cms.entity;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kylin.common.core.entity.DataEntity;
import lombok.Data;

/**
 * 专家管理对象
 * 
 * @author wuhao
 * @version 1.0 - 2025-10-24
 */
@Data
@TableName("cms_expert")
public class Expert extends DataEntity<Expert>
{

    /** 编号 */
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 专家姓名 */
    @Excel(name = "专家姓名")
    private String name;

    /** 一句话简短描述 */
    @Excel(name = "一句话简短描述")
    private String description;

    /** 专家头像 */
    @Excel(name = "专家头像")
    private String avatar;

    /** 头像文件ID */
    private String avatarFileId;

    /** 职称 */
    @Excel(name = "职称")
    private String title;

    /** 所属机构 */
    @Excel(name = "所属机构")
    private String organization;

    /** 专家级别 */
    @Excel(name = "专家级别")
    private String level;

    /** 级别背景色 */
    @Excel(name = "级别背景色")
    private String levelBgColor;

    /** 级别文字色 */
    @Excel(name = "级别文字色")
    private String levelColor;

    /** 项目数量 */
    @Excel(name = "项目数量")
    private Integer projects;

    /** 论文数量 */
    @Excel(name = "论文数量")
    private Integer papers;

    /** 专利数量 */
    @Excel(name = "专利数量")
    private Integer patents;

    /** 获奖数量 */
    @Excel(name = "获奖数量")
    private Integer awards;

    /** 研究领域，json数组 */
    @Excel(name = "研究领域")
    private String fields;

    /** 分类ID，json数组 */
    @Excel(name = "分类ID")
    private String categoryIds;

    /** 个人简介 */
    @Excel(name = "个人简介")
    private String bio;

    /** 主要成就，json数组 */
    @Excel(name = "主要成就")
    private String achievements;

    /** 代表性论文，json数组 */
    @Excel(name = "代表性论文")
    private String representativePapers;

    /** 邮箱 */
    @Excel(name = "邮箱")
    private String email;

    /** 办公室 */
    @Excel(name = "办公室")
    private String office;

    /** 是否显示：0否，1是 */
    @Excel(name = "是否显示")
    private String isShow;

    /** 是否推荐到首页 */
    private String isHome;

    /** 排序 */
    @Excel(name = "排序")
    private Long showSort;

}

