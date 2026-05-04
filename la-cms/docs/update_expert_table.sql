-- ----------------------------
-- 专家管理表字段更新脚本
-- 如果您已经创建了 cms_expert 表，请执行此脚本添加新字段
-- 执行日期：2025-10-24
-- ----------------------------

-- 添加一句话简短描述字段（在 name 字段之后）
ALTER TABLE `cms_expert` 
ADD COLUMN `description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '一句话简短描述' AFTER `name`;

-- 添加分类ID字段（在 fields 字段之后）
ALTER TABLE `cms_expert` 
ADD COLUMN `category_ids` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '分类ID，json数组' AFTER `fields`;

-- 更新示例数据（可选，如果已有数据可忽略）
UPDATE `cms_expert` 
SET `description` = '中国科学院院士，长期从事计算机视觉与深度学习研究',
    `category_ids` = '[1,2,3]'
WHERE `id` = 1;

