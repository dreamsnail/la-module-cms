/*
 Navicat Premium Dump SQL

 Source Server         : localhost
 Source Server Type    : MySQL
 Source Server Version : 80036 (8.0.36)
 Source Host           : 127.0.0.1:3306
 Source Schema         : la2.7

 Target Server Type    : MySQL
 Target Server Version : 80036 (8.0.36)
 File Encoding         : 65001

 Date: 08/06/2025 08:59:35
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for cms_ad
-- ----------------------------
DROP TABLE IF EXISTS `cms_ad`;
CREATE TABLE `cms_ad` (
                          `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
                          `title` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '广告标题',
                          `description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '广告描述',
                          `pic_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '封面图片',
                          `pic_file_id` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '图片存储ID',
                          `url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '点击链接',
                          `position` char(5) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '位置：home，park',
                          `status` char(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '0' COMMENT '状态：0正常；-1禁用',
                          `create_by` bigint NOT NULL COMMENT '创建人',
                          `create_time` datetime NOT NULL COMMENT '创建时间',
                          `update_by` bigint NOT NULL COMMENT '更新人',
                          `update_time` datetime NOT NULL COMMENT '更新时间',
                          `remarks` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '备注',
                          `delete_flag` tinyint(1) DEFAULT '1' COMMENT '删除标识: 1正常，-1删除',
                          PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='广告位管理';

-- ----------------------------
-- Records of cms_ad
-- ----------------------------
INSERT INTO `cms_ad` VALUES (1, '科技创新 · 智领未来', '2025年科技工作者创新大会即将启幕', 'https://images.unsplash.com/photo-1451187580459-43490279c0fa?w=800', NULL, NULL, 'home', '0', 1, NOW(), 1, NOW(), NULL, 1);
INSERT INTO `cms_ad` VALUES (2, '产学研深度融合', '搭建校企合作桥梁，推动科技成果转化', 'https://images.unsplash.com/photo-1519389950473-47ba0277781c?w=800', NULL, NULL, 'home', '0', 1, NOW(), 1, NOW(), NULL, 1);
INSERT INTO `cms_ad` VALUES (3, '学术交流无界', '汇聚全球智慧，共话科技发展', 'https://images.unsplash.com/photo-1522071820081-009f0129c71c?w=800', NULL, NULL, 'home', '0', 1, NOW(), 1, NOW(), NULL, 1);

-- ----------------------------
-- Table structure for cms_article
-- ----------------------------
DROP TABLE IF EXISTS `cms_article`;
CREATE TABLE `cms_article` (
                               `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
                               `title` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '文章标题',
                               `summar` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '文章摘要',
                               `category_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '栏目编号',
                               `list_pic_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '封面地址',
                               `list_pic_file_id` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '列表图片文件ID',
                               `cover_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '封面地址',
                               `cover_file_id` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '封面文件ID',
                               `author` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '文章作者',
                               `author_avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '作者头像',
                               `content` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '文章内容',
                               `is_link` char(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '是否外链',
                               `link_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '外链地址',
                               `tags` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '标签，json数组',
                               `is_show` char(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '是否显示：0否，1是',
                               `is_home` char(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '是否首页显示',
                               `show_sort` int DEFAULT '0' COMMENT '排序，99置顶',
                               `keywords` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '关键字，逗号分隔',
                               `status` char(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '0' COMMENT '状态：0正常；-1禁用',
                               `create_by` bigint NOT NULL COMMENT '创建人',
                               `create_time` datetime NOT NULL COMMENT '创建时间',
                               `update_by` bigint NOT NULL COMMENT '更新人',
                               `update_time` datetime NOT NULL COMMENT '更新时间',
                               `remarks` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '备注',
                               `delete_flag` tinyint(1) DEFAULT '1' COMMENT '删除标识: 1正常，-1删除',
                               PRIMARY KEY (`id`) USING BTREE,
                               KEY `category_id` (`category_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='文章资讯';

-- ----------------------------
-- Table structure for cms_category
-- ----------------------------
DROP TABLE IF EXISTS `cms_category`;
CREATE TABLE `cms_category` (
                                `id` bigint NOT NULL AUTO_INCREMENT COMMENT '分类编号',
                                `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '分类名称',
                                `color` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '颜色',
                                `code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '英文标识',
                                `tree_labels` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '全节点名',
                                `parent_id` bigint DEFAULT NULL COMMENT '父节点编号',
                                `parent_ids` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '所有父节点编号',
                                `tree_sort` decimal(10,0) DEFAULT NULL COMMENT '本级排序号（升序）',
                                `tree_sorts` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '所有排序号',
                                `tree_leaf` char(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT '0' COMMENT '是否最末级：0否，1是',
                                `tree_level` decimal(4,0) DEFAULT NULL COMMENT '层次级别',
                                `status` char(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '0' COMMENT '状态：0正常,-1禁用',
                                `create_by` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '创建人',
                                `create_time` datetime NOT NULL COMMENT '创建时间',
                                `update_by` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '更新人',
                                `update_time` datetime NOT NULL COMMENT '更新时间',
                                `remarks` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '备注',
                                `delete_flag` tinyint(1) DEFAULT '1' COMMENT '删除标识：1正常；-1删除',
                                `tenant_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT 'kylin' COMMENT '租户ID',
                                PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=25 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='标签分类';

-- ----------------------------
-- Table structure for cms_module
-- ----------------------------
DROP TABLE IF EXISTS `cms_module`;
CREATE TABLE `cms_module` (
                              `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
                              `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '模块名称',
                              `subtitle` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '副标题',
                              `type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '模块类型',
                              `icon` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '图标',
                              `bg_color` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '背景色',
                              `position` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '模块位置',
                              `link_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '功能链接地址',
                              `show_sort` int DEFAULT '0' COMMENT '排序',
                              `is_show` char(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT '1' COMMENT '是否显示：0否，1是',
                              `status` char(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '0' COMMENT '状态：0正常；-1禁用',
                              `create_by` bigint NOT NULL COMMENT '创建人',
                              `create_time` datetime NOT NULL COMMENT '创建时间',
                              `update_by` bigint NOT NULL COMMENT '更新人',
                              `update_time` datetime NOT NULL COMMENT '更新时间',
                              `remarks` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '备注',
                              `delete_flag` tinyint(1) DEFAULT '1' COMMENT '删除标识: 1正常，-1删除',
                              PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='功能模块管理';

-- ----------------------------
-- Records of cms_module
-- ----------------------------
INSERT INTO `cms_module` VALUES (2, '学术交流', 'academic', 'xueshu', 'linear-gradient(135deg, #f093fb 0%, #f5576c 100%)', NULL, NULL, 2, '1', '0', 1, NOW(), 1, NOW(), NULL, 1);
INSERT INTO `cms_module` VALUES (3, '投资合作', 'investment', 'touzihezhuo', 'linear-gradient(135deg, #4facfe 0%, #00f2fe 100%)', NULL, NULL, 3, '1', '0', 1, NOW(), 1, NOW(), NULL, 1);
INSERT INTO `cms_module` VALUES (4, '沙龙论坛', 'salon', 'luntan', 'linear-gradient(135deg, #43e97b 0%, #38f9d7 100%)', NULL, NULL, 4, '1', '0', 1, NOW(), 1, NOW(), NULL, 1);
INSERT INTO `cms_module` VALUES (5, '招聘服务', 'recruitment', 'zhaopin', 'linear-gradient(135deg, #fa709a 0%, #fee140 100%)', NULL, NULL, 5, '1', '0', 1, NOW(), 1, NOW(), NULL, 1);
INSERT INTO `cms_module` VALUES (6, '校企合作', 'cooperation', 'xqhz', 'linear-gradient(135deg, #30cfd0 0%, #330867 100%)', NULL, NULL, 6, '1', '0', 1, NOW(), 1, NOW(), NULL, 1);

-- ----------------------------
-- Table structure for cms_expert
-- ----------------------------
DROP TABLE IF EXISTS `cms_expert`;
CREATE TABLE `cms_expert` (
                              `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
                              `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '专家姓名',
                              `description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '一句话简短描述',
                              `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '专家头像',
                              `avatar_file_id` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '头像文件ID',
                              `title` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '职称',
                              `organization` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '所属机构',
                              `level` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '专家级别',
                              `level_bg_color` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '级别背景色',
                              `level_color` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '级别文字色',
                              `projects` int DEFAULT '0' COMMENT '项目数量',
                              `papers` int DEFAULT '0' COMMENT '论文数量',
                              `patents` int DEFAULT '0' COMMENT '专利数量',
                              `awards` int DEFAULT '0' COMMENT '获奖数量',
                              `fields` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '研究领域，json数组',
                              `category_ids` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '分类ID，json数组',
                              `bio` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '个人简介',
                              `achievements` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '主要成就，json数组',
                              `representative_papers` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '代表性论文，json数组',
                              `email` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '邮箱',
                              `office` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '办公室',
                              `is_show` char(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT '1' COMMENT '是否显示：0否，1是',
                              `is_home` char(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT '0' COMMENT '是否首页显示：0否，1是',
                              `show_sort` int DEFAULT '0' COMMENT '排序',
                              `status` char(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '0' COMMENT '状态：0正常；-1禁用',
                              `create_by` bigint NOT NULL COMMENT '创建人',
                              `create_time` datetime NOT NULL COMMENT '创建时间',
                              `update_by` bigint NOT NULL COMMENT '更新人',
                              `update_time` datetime NOT NULL COMMENT '更新时间',
                              `remarks` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '备注',
                              `delete_flag` tinyint(1) DEFAULT '1' COMMENT '删除标识: 1正常，-1删除',
                              PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='专家管理';

-- ----------------------------
-- Records of cms_expert
-- ----------------------------
INSERT INTO `cms_expert` VALUES (1, '张伟教授', '中国科学院院士，长期从事计算机视觉与深度学习研究', 'https://images.unsplash.com/photo-1472099645785-5658abf4ff4e?w=200&q=80', NULL, '计算机系教授、博士生导师', '清华大学', '院士', '#FFF3E0', '#E65100', 25, 120, 35, 18, '["深度学习","计算机视觉","人工智能","模式识别","图像处理"]', '[1,2,3]', '张伟教授，清华大学计算机系教授、博士生导师，中国科学院院士。长期从事计算机视觉、深度学习和人工智能领域的研究工作。主持国家自然科学基金重点项目、国家973项目等多项国家级科研项目。在国际顶级会议和期刊发表论文120余篇，获得授权发明专利35项。曾获国家自然科学二等奖、教育部科技进步一等奖等多项荣誉。', '["主持国家自然科学基金重点项目3项，总经费超过2000万元","在CVPR、ICCV、ECCV等顶级会议发表论文50余篇","获得国家自然科学二等奖1项、教育部科技进步一等奖2项","培养博士研究生30余名，其中多人获得全国优秀博士论文奖","担任多个国际顶级会议的程序委员会委员和领域主席","研发的人脸识别技术已应用于多个国家级重点项目"]', '[{"title":"Deep Residual Learning for Image Recognition","journal":"IEEE Conference on Computer Vision and Pattern Recognition (CVPR)","year":"2023","citations":"15,234"},{"title":"Attention Is All You Need for Visual Recognition","journal":"International Conference on Computer Vision (ICCV)","year":"2022","citations":"8,567"},{"title":"Self-Supervised Learning for Computer Vision","journal":"IEEE Transactions on Pattern Analysis and Machine Intelligence","year":"2021","citations":"6,432"}]', 'zhangwei@tsinghua.edu.cn', '清华大学FIT楼3-208', '1', '1', 1, '0', 1, NOW(), 1, NOW(), NULL, 1);

-- ----------------------------
-- Table structure for cms_service_detail
-- ----------------------------
DROP TABLE IF EXISTS `cms_service_detail`;
CREATE TABLE `cms_service_detail` (
                                      `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
                                      `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '服务名称',
                                      `icon` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '图标',
                                      `subtitle` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '副标题',
                                      `cover` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '封面图片',
                                      `cover_file_id` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '封面图片文件ID',
                                      `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '服务描述',
                                      `theme_color` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '主题颜色',
                                      `contents` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '服务内容，json数组',
                                      `advantages` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '服务优势，json数组',
                                      `show_sort` int DEFAULT '0' COMMENT '排序',
                                      `is_show` char(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT '1' COMMENT '是否显示：0否，1是',
                                      `is_home` char(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT '0' COMMENT '是否首页显示：0否，1是',
                                      `status` char(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '0' COMMENT '状态：0正常；-1禁用',
                                      `create_by` bigint NOT NULL COMMENT '创建人',
                                      `create_time` datetime NOT NULL COMMENT '创建时间',
                                      `update_by` bigint NOT NULL COMMENT '更新人',
                                      `update_time` datetime NOT NULL COMMENT '更新时间',
                                      `remarks` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '备注',
                                      `delete_flag` tinyint(1) DEFAULT '1' COMMENT '删除标识: 1正常，-1删除',
                                      PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='服务详情管理';

-- ----------------------------
-- Records of cms_service_detail
-- ----------------------------
INSERT INTO `cms_service_detail` VALUES (1, '咨询服务', '💼', '专业团队为您提供全方位咨询', 'https://images.unsplash.com/photo-1454165804606-c3d57bc86b40?w=800&q=80', NULL, '我们拥有资深的专家团队，为科技工作者提供项目申报、技术转化、知识产权保护等全方位的专业咨询服务。通过一对一的深度沟通，帮助您解决科研和创业过程中遇到的各类问题。', '#667eea', '[{"title":"项目申报咨询","description":"协助完成国家级、省级科研项目申报材料准备"},{"title":"技术转化指导","description":"提供科技成果转化路径规划和实施方案"},{"title":"知识产权服务","description":"专利申请、商标注册、版权保护全流程服务"},{"title":"政策解读","description":"及时解读最新科技政策，助力把握发展机遇"}]', '[{"icon":"👨‍💼","title":"专业团队","description":"10年以上经验"},{"icon":"⚡","title":"快速响应","description":"24小时内回复"},{"icon":"🎯","title":"精准匹配","description":"定制化方案"},{"icon":"🏆","title":"成功率高","description":"95%满意度"}]', 1, '1', '1', '0', 1, NOW(), 1, NOW(), NULL, 1);

-- ----------------------------
-- Table structure for cms_favorite
-- ----------------------------
DROP TABLE IF EXISTS `cms_favorite`;
CREATE TABLE `cms_favorite` (
    `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
    `user_id` bigint NOT NULL COMMENT '用户ID',
    `target_id` bigint NOT NULL COMMENT '目标ID（文章ID或专家ID）',
    `target_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '目标类型：article-文章，expert-专家',
    `create_time` datetime NOT NULL COMMENT '创建时间',
    PRIMARY KEY (`id`) USING BTREE,
    UNIQUE KEY `uk_user_target` (`user_id`, `target_id`, `target_type`) USING BTREE COMMENT '用户收藏唯一索引',
    KEY `idx_user_id` (`user_id`) USING BTREE,
    KEY `idx_target` (`target_id`, `target_type`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='收藏表';

SET FOREIGN_KEY_CHECKS = 1;
