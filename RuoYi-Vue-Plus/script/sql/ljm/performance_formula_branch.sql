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

 Date: 04/10/2024 13:36:09
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for performance_formula_branch
-- ----------------------------
DROP TABLE IF EXISTS `performance_formula_branch`;
CREATE TABLE `performance_formula_branch`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `performance_formula_id` bigint NOT NULL COMMENT '绩效公式id',
  `condition` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '条件',
  `value` int NULL DEFAULT 0 COMMENT '值',
  `order` int NULL DEFAULT 0 COMMENT '排序',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `performance_formula_id`(`performance_formula_id` ASC) USING BTREE,
  CONSTRAINT `performance_formula_branch_ibfk_1` FOREIGN KEY (`performance_formula_id`) REFERENCES `performance_formula` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '绩效公式分支' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of performance_formula_branch
-- ----------------------------

SET FOREIGN_KEY_CHECKS = 1;
