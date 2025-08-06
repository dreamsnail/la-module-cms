package com.kylin.cms.entity;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kylin.common.core.entity.DataEntity;
import lombok.Data;

/**
 * 广告位管理对象
 * 
 * @author wuhao
 * @version 1.0 - 2023-07-24
 */
@Data
@TableName("cms_ad")
public class Ad extends DataEntity<Ad>
{

    /** 编号 */
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 封面图片 */
    @Excel(name = "封面图片")
    private String picUrl;

    private String picFileId;

    /** 点击链接 */
    @Excel(name = "点击链接")
    private String url;

    /** 位置：home，park */
    @Excel(name = "位置：home，park")
    private String position;

 }

