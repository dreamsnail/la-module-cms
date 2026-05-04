-- ----------------------------
-- 为 cms_module 表添加 subtitle（副标题）字段
-- 执行日期：2025-10-27
-- ----------------------------

ALTER TABLE `cms_module` 
ADD COLUMN `subtitle` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '副标题' AFTER `name`;

