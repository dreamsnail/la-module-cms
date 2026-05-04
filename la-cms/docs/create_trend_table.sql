/*
 系统动态表创建SQL
 
 Date: 2025-11-02
 Author: wuhao
 Description: 创建系统动态信息表，用于展示系统级别的动态提示
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for cms_trend
-- ----------------------------
DROP TABLE IF EXISTS `cms_trend`;
CREATE TABLE `cms_trend` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '动态内容',
  `type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '动态类型：register-用户注册，article-文章发布，expert-专家入驻，service-服务发布，system-系统通知，other-其他',
  `icon` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '动态图标',
  `color` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '动态颜色',
  `is_show` char(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT '1' COMMENT '是否显示：0否，1是',
  `show_sort` int DEFAULT '0' COMMENT '排序，数值越大越靠前',
  `status` char(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '0' COMMENT '状态：0正常；-1禁用',
  `create_by` bigint NOT NULL COMMENT '创建人',
  `create_time` datetime NOT NULL COMMENT '创建时间',
  `update_by` bigint NOT NULL COMMENT '更新人',
  `update_time` datetime NOT NULL COMMENT '更新时间',
  `remarks` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '备注',
  `delete_flag` tinyint(1) DEFAULT '1' COMMENT '删除标识: 1正常，-1删除',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_type` (`type`) USING BTREE,
  KEY `idx_create_time` (`create_time`) USING BTREE,
  KEY `idx_show_sort` (`show_sort`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='系统动态信息';

-- ----------------------------
-- Records of cms_trend (示例数据)
-- ----------------------------
INSERT INTO `cms_trend` VALUES 
(1, '张三 注册了会员', 'register', '👋', '#4CAF50', '1', 0, '0', 1, NOW(), 1, NOW(), NULL, 1),
(2, '李四 发布了文章《人工智能的发展趋势》', 'article', '📝', '#2196F3', '1', 0, '0', 1, NOW(), 1, NOW(), NULL, 1),
(3, '专家 王教授 入驻了平台', 'expert', '👨‍🔬', '#FF9800', '1', 0, '0', 1, NOW(), 1, NOW(), NULL, 1),
(4, '赵六 发布了服务《技术咨询》', 'service', '🛠️', '#9C27B0', '1', 0, '0', 1, NOW(), 1, NOW(), NULL, 1),
(5, '系统维护通知：今晚22:00-24:00进行系统升级', 'system', '📢', '#F44336', '1', 99, '0', 1, NOW(), 1, NOW(), NULL, 1);

SET FOREIGN_KEY_CHECKS = 1;
