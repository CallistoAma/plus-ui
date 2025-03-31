/*
 Navicat Premium Data Transfer

 Source Server         : 47.99.86.118
 Source Server Type    : MySQL
 Source Server Version : 80300 (8.3.0)
 Source Host           : 47.99.86.118:3307
 Source Schema         : kygl

 Target Server Type    : MySQL
 Target Server Version : 80300 (8.3.0)
 File Encoding         : 65001

 Date: 04/10/2024 13:35:32
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for achievement_property
-- ----------------------------
DROP TABLE IF EXISTS `achievement_property`;
CREATE TABLE `achievement_property`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `achievement_type_id` bigint NULL DEFAULT NULL COMMENT '成果id',
  `name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '名称',
  `label` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '标签',
  `type` int NULL DEFAULT NULL COMMENT '字段类型:0-varchar,1-int,2-bigint,3-decimal,4-datetime,5-text',
  `form_type` int NULL DEFAULT NULL,
  `is_required` int NULL DEFAULT NULL COMMENT '是否必填:0-否,1-是',
  `is_show` int NULL DEFAULT NULL COMMENT '是否显示:0-否,1-是',
  `is_index` tinyint(1) NULL DEFAULT 0 COMMENT '是否为成果指标',
  `dict_type` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '字典类型',
  `sort` int NULL DEFAULT NULL COMMENT '排序',
  `description` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '描述',
  `placeholder` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '占位符',
  `create_dept` bigint NULL DEFAULT NULL COMMENT '创建科室',
  `create_by` bigint NULL DEFAULT NULL COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` bigint NULL DEFAULT NULL COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `achievement_type_id`(`achievement_type_id` ASC, `name` ASC) USING BTREE,
  CONSTRAINT `achievement_property_ibfk_1` FOREIGN KEY (`achievement_type_id`) REFERENCES `achievement_type` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '科研成果属性' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of achievement_property
-- ----------------------------
INSERT INTO `achievement_property` VALUES (1, 1, 'source == \"SCIE\"', 'SCIE收录论文', 1, NULL, NULL, NULL, 1, NULL, 1, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `achievement_property` VALUES (2, 1, 'corresponding_author != \"\"', '通讯作者', 1, NULL, NULL, NULL, 1, NULL, 2, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `achievement_property` VALUES (3, 1, 'is_corresponding_author', '测试', 1, NULL, NULL, NULL, 1, NULL, 3, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '0');

SET FOREIGN_KEY_CHECKS = 1;
