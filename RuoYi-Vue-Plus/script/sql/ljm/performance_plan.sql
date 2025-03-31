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

 Date: 04/10/2024 13:36:25
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for performance_plan
-- ----------------------------
DROP TABLE IF EXISTS `performance_plan`;
CREATE TABLE `performance_plan`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `depart_id` bigint NULL DEFAULT NULL COMMENT '科室id',
  `post_id` bigint NULL DEFAULT NULL COMMENT '岗位id',
  `name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '考核方案名称',
  `create_dept` bigint NULL DEFAULT NULL COMMENT '创建科室',
  `create_by` bigint NULL DEFAULT NULL COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` bigint NULL DEFAULT NULL COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `depart_id`(`depart_id` ASC) USING BTREE,
  INDEX `post_id`(`post_id` ASC) USING BTREE,
  CONSTRAINT `performance_plan_ibfk_1` FOREIGN KEY (`depart_id`) REFERENCES `sys_dept` (`dept_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `performance_plan_ibfk_2` FOREIGN KEY (`post_id`) REFERENCES `sys_post` (`post_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 1821420759469322242 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '绩效考核方案' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of performance_plan
-- ----------------------------
INSERT INTO `performance_plan` VALUES (1821419482228256770, 1815741194685071361, 2, '研究中心考核方案', 103, 1, '2024-08-08 13:33:40', 1, '2024-08-08 13:55:00', NULL, '0');
INSERT INTO `performance_plan` VALUES (1821420759469322241, 103, 2, '主任考核方案', 103, 1, '2024-08-08 13:38:44', 1, '2024-08-08 13:38:44', NULL, '0');

SET FOREIGN_KEY_CHECKS = 1;
