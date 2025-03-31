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

 Date: 04/10/2024 13:35:58
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for performance_branch_strategy
-- ----------------------------
DROP TABLE IF EXISTS `performance_branch_strategy`;
CREATE TABLE `performance_branch_strategy`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `label` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '标签',
  `description` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '描述',
  `bean` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT 'bean',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '公式分支策略' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of performance_branch_strategy
-- ----------------------------
INSERT INTO `performance_branch_strategy` VALUES (1, '唯一值', '', 'orderStrategy');
INSERT INTO `performance_branch_strategy` VALUES (2, '最大值', '', 'maxStrategy');
INSERT INTO `performance_branch_strategy` VALUES (3, '求和', '', 'sumStrategy');

SET FOREIGN_KEY_CHECKS = 1;
