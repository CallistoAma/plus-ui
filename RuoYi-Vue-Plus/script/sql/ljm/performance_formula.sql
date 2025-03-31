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

 Date: 04/10/2024 13:36:17
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for performance_formula
-- ----------------------------
DROP TABLE IF EXISTS `performance_formula`;
CREATE TABLE `performance_formula`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `plan_id` bigint NOT NULL COMMENT '方案id',
  `achievement_type_id` bigint NOT NULL COMMENT '成果类型id',
  `strategy_id` bigint NOT NULL COMMENT '分支策略id',
  `name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '名称',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '描述',
  `weight` int NULL DEFAULT 1 COMMENT '权重',
  `maximum` int NULL DEFAULT -1 COMMENT '最大值',
  `create_dept` bigint NULL DEFAULT NULL COMMENT '创建科室',
  `create_by` bigint NULL DEFAULT NULL COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` bigint NULL DEFAULT NULL COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `achievement_type_id`(`achievement_type_id` ASC, `plan_id` ASC) USING BTREE,
  UNIQUE INDEX `achievement_type_id_2`(`achievement_type_id` ASC, `name` ASC) USING BTREE,
  INDEX `plan_id`(`plan_id` ASC) USING BTREE,
  INDEX `strategy_id`(`strategy_id` ASC) USING BTREE,
  CONSTRAINT `performance_formula_ibfk_1` FOREIGN KEY (`achievement_type_id`) REFERENCES `achievement_type` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `performance_formula_ibfk_2` FOREIGN KEY (`plan_id`) REFERENCES `performance_plan` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `performance_formula_ibfk_3` FOREIGN KEY (`strategy_id`) REFERENCES `performance_branch_strategy` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 1821420954131165187 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '绩效公式' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of performance_formula
-- ----------------------------
INSERT INTO `performance_formula` VALUES (1821420164800901122, 1821419482228256770, 1, 1, '研究中心考核公式', '', 10, 100, 103, 1, '2024-08-08 13:36:22', 1, '2024-08-08 13:36:22', NULL, '0');
INSERT INTO `performance_formula` VALUES (1821420954131165186, 1821420759469322241, 1, 3, '主人考核公式', '', 10, 100, 103, 1, '2024-08-08 13:39:30', 1, '2024-08-08 13:39:30', NULL, '0');

SET FOREIGN_KEY_CHECKS = 1;
