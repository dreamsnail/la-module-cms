-- 为文章表添加父类ID字段
-- 执行时间：2023-10-30
-- 作者：wuhao

-- 添加父类ID字段
ALTER TABLE cms_article ADD COLUMN parent_id BIGINT(20) NULL COMMENT '父类ID' AFTER category_id;

-- 添加索引以提高查询性能
CREATE INDEX idx_cms_article_parent_id ON cms_article(parent_id);

-- 添加复合索引，用于按父类ID和状态查询
CREATE INDEX idx_cms_article_parent_status ON cms_article(parent_id, status, is_show);

-- 更新现有数据的注释（可选）
ALTER TABLE cms_article MODIFY COLUMN parent_id BIGINT(20) NULL COMMENT '父类ID，用于分类层级查询';

-- 验证字段添加成功
SELECT 
    COLUMN_NAME,
    DATA_TYPE,
    IS_NULLABLE,
    COLUMN_DEFAULT,
    COLUMN_COMMENT
FROM INFORMATION_SCHEMA.COLUMNS 
WHERE TABLE_SCHEMA = DATABASE() 
    AND TABLE_NAME = 'cms_article' 
    AND COLUMN_NAME = 'parent_id';

-- 验证索引创建成功
SHOW INDEX FROM cms_article WHERE Key_name LIKE '%parent%';
