package com.kylin.cms.entity;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.kylin.common.core.entity.DataEntity;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 文章资讯对象
 * 
 * @author wuhao
 * @version 1.0 - 2023-07-24
 */
@Data
@TableName("cms_article")
public class Article extends DataEntity<Article>
{

    /** 编号 */
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 文章标题 */
    @Excel(name = "文章标题")
    private String title;

    /** 文章摘要 */
    @Excel(name = "文章摘要")
    private String summar;

    /** 栏目编号 */
    @Excel(name = "栏目编号")
    private String categoryId;

    /** 父类ID */
    @Excel(name = "父类ID")
    private Long parentId;

    /** 分类名称 */
    @TableField(exist = false)
    private String categoryName;

    /** 封面地址 */
    @Excel(name = "封面地址")
    private String listPicUrl;

    /** 封面图片文件ID */
    private String listPicFileId;

    /** 封面地址 */
    @Excel(name = "封面地址")
    private String coverUrl;

    /** 封面图片文件ID */
    private String coverFileId;

    /** 文章作者 */
    @Excel(name = "文章作者")
    private String author;

    /** 作者头像 */
    @Excel(name = "作者头像")
    private String authorAvatar;

    /** 文章内容 */
    @Excel(name = "文章内容")
    private String content;

    /**
     * 编辑模式：01-富文本；02-源码，方便发布公众号文章，直接拷贝html代码即可
     */
    private String model;

    /** 是否外链 */
    private String isLink;
    
    /** 链接地址 */
    private String linkUrl;
    
    /** 标签，json数组 */
    @Excel(name = "标签，json数组")
    private String tags;

    /** 是否显示：0否，1是 */
    @Excel(name = "是否显示：0否，1是")
    private String isShow;

    /** 是否推荐到首页 */
    private String isHome;
    
    /** 是否热门精选 */
    private String isHot;
    
    /** 是否专栏：0-否；1-是 */
    private String isColumn;

    /** 专栏ID */
    private Long columnId;

    /** 排序，99置顶 */
    @Excel(name = "排序，99置顶")
    private Long showSort;

    /** 关键字，逗号分隔 */
    @Excel(name = "关键字，逗号分隔")
    private String keywords;

    /** 附件地址 */
    private String fileUrl;

    /** 扩展信息对象 */
    private Object extend;

 }

