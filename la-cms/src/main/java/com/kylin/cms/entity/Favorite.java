package com.kylin.cms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * 收藏对象
 * 
 * @author wuhao
 * @version 1.0 - 2025-10-28
 */
@Data
@TableName("cms_favorite")
public class Favorite implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 编号 */
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 用户ID */
    private Long userId;

    /** 目标ID（文章ID或专家ID） */
    private Long targetId;

    /** 目标类型：article-文章，expert-专家 */
    private String targetType;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /** 目标对象详情（文章或专家的完整信息） */
    @TableField(exist = false)
    private Object targetData;
}

