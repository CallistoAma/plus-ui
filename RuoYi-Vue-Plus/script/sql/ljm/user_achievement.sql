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

 Date: 04/10/2024 13:36:39
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for user_achievement
-- ----------------------------
DROP TABLE IF EXISTS `user_achievement`;
CREATE TABLE `user_achievement`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `user_id` bigint NOT NULL COMMENT '用户id',
  `achievement_type_id` bigint NOT NULL COMMENT '成果类型id',
  `achievement_id` bigint NOT NULL COMMENT '成果id',
  `achievement_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '成果名称',
  `dept` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '科室名称',
  `status` int NULL DEFAULT 0 COMMENT '审核状态:0-未通过,1-通过',
  `academic_misconduct` int NULL DEFAULT 0 COMMENT '学术预警:0-否,1-是',
  `academic_misconduct_status` int NULL DEFAULT 0 COMMENT '预警状态:0-未处理,1-已处理',
  `academic_misconduct_reason` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '预警原因',
  `academic_misconduct_update_time` datetime NULL DEFAULT NULL COMMENT '预警时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `user_id`(`user_id` ASC) USING BTREE,
  INDEX `achievement_type_id`(`achievement_type_id` ASC) USING BTREE,
  CONSTRAINT `user_achievement_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `sys_user` (`user_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `user_achievement_ibfk_2` FOREIGN KEY (`achievement_type_id`) REFERENCES `achievement_type` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 27 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '成果与人员关系' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of user_achievement
-- ----------------------------
INSERT INTO `user_achievement` VALUES (2, 1, 1, 2, 'Prussian Blue Nanozyme as a Pyroptosis Inhibitor Alleviates Neurodegeneration', '超声医学科', 0, 0, 0, NULL, NULL, '2024-03-02 14:23:30');
INSERT INTO `user_achievement` VALUES (3, 1, 1, 3, 'Bioactive Iridium Nanoclusters with Glutathione Depletion Ability for Enhanced Sonodynamic-Triggered Ferroptosis-Like Cancer Cell Death', '超声医学科', 1, 0, 0, NULL, NULL, '2024-03-02 14:23:30');
INSERT INTO `user_achievement` VALUES (4, 1, 1, 4, '2D antimonene-integrated composite nanomedicine for augmented low-temperature photonic tumor hyperthermia by reversing cell thermoresistance', '超声医学科', 1, 0, 0, NULL, NULL, '2024-03-02 14:23:30');
INSERT INTO `user_achievement` VALUES (5, 1, 1, 5, 'An electromagnetically actuated magneto-nanozyme mediated synergistic therapy for destruction and eradication of biofilm', '超声医学科', 1, 0, 0, NULL, NULL, '2024-03-02 14:23:30');
INSERT INTO `user_achievement` VALUES (6, 1, 1, 6, 'Synergistic Integration and Pharmacomechanical Function of Enzyme-Magnetite Nanoparticle Swarms for Low-Dose Fast Thrombolysis', '超声医学科', 1, 0, 0, NULL, NULL, '2024-03-02 14:23:30');
INSERT INTO `user_achievement` VALUES (7, 1, 1, 7, 'Phase-change cascaded nanomedicine for intensive photothermal-enhanced nanocatalytic therapy via tumor oxidative stress amplification', '超声医学科', 1, 0, 0, NULL, NULL, '2024-03-02 14:23:30');
INSERT INTO `user_achievement` VALUES (8, 1, 1, 8, 'Evaluation of Carotid Artery Atherosclerosis and Arterial Stiffness in Cardiovascular Disease Risk: An Ongoing Prospective Study From the Kailuan Cohort', '超声医学科', 1, 0, 0, NULL, NULL, '2024-03-02 14:23:30');
INSERT INTO `user_achievement` VALUES (9, 1, 1, 9, 'A prediction equation to estimate vascular endothelial function in different body mass index populations', '超声医学科', 1, 0, 0, NULL, NULL, '2024-03-02 14:23:30');
INSERT INTO `user_achievement` VALUES (10, 1, 1, 10, 'Protocol of Kupffer phase whole liver scan for metastases: A single-center prospective study', '超声医学科', 1, 0, 0, NULL, NULL, '2024-03-02 14:23:30');
INSERT INTO `user_achievement` VALUES (11, 1, 1, 11, 'Emerging High-Frequency Ultrasound Imaging in Medical Cosmetology', '超声医学科', 1, 0, 0, NULL, NULL, '2024-03-02 14:23:30');
INSERT INTO `user_achievement` VALUES (12, 1, 1, 12, 'Metal-Organic Framework-Based Nanotherapeutics With Tumor Hypoxia-Relieving Ability for Synergistic Sonodynamic/Chemo-therapy', '超声医学科', 1, 0, 0, NULL, NULL, '2024-03-02 14:23:30');
INSERT INTO `user_achievement` VALUES (13, 1, 1, 13, 'Cu(II) Coordination Complex: Anti-Thyroid Carcinoma Activity by Initiating Reactive Oxygen Species Accumulation and Inducing Cell Apoptosis', '超声医学科', 1, 0, 0, NULL, NULL, '2024-03-02 14:23:30');
INSERT INTO `user_achievement` VALUES (14, 1, 1, 14, 'Failure mode effect and criticality analysis of ultrasound device by classification tracking', '超声医学科', 1, 0, 0, NULL, NULL, '2024-03-02 14:23:30');
INSERT INTO `user_achievement` VALUES (15, 1, 1, 15, 'Low-frequency ultrasound combined with microbubbles improves gene transfection in prostate cancer cells in vitro and in vivo', '超声医学科', 1, 0, 0, NULL, NULL, '2024-03-02 14:23:30');
INSERT INTO `user_achievement` VALUES (16, 1, 2, 16, 'Human Breast Milk-Derived Exosomal miR-148a-3p Protects Against Necrotizing Enterocolitis by Regulating p53 and Sirtuin 1', '儿科', 1, 0, 0, NULL, NULL, '2024-03-02 14:23:30');
INSERT INTO `user_achievement` VALUES (17, 1, 2, 17, 'Blockade of NLRP3/Caspase-1/IL-1 beta Regulated Th17/Treg Immune Imbalance and Attenuated the Neutrophilic Airway Inflammation in an Ovalbumin-Induced Murine Model of Asthma', '儿科', 1, 0, 0, NULL, NULL, '2024-03-02 14:23:30');
INSERT INTO `user_achievement` VALUES (18, 1, 2, 18, 'A prediction study of IL-18 and IFN-gamma in glucocorticoid treatment response in infants and young children with severe Mycoplasma pneumoniae pneumonia', '儿科', 1, 0, 0, NULL, NULL, '2024-03-02 14:23:30');
INSERT INTO `user_achievement` VALUES (19, 1, 2, 19, 'Analysis of the effect of phototherapy on intestinal probiotics and metabolism in newborns with jaundice', '儿科', 1, 0, 0, NULL, NULL, '2024-03-02 14:23:30');
INSERT INTO `user_achievement` VALUES (20, 1, 2, 20, 'Autoantibody of interleukin-17A induced by recombinant Mycobacterium smegmatis attenuates airway inflammation in mice with neutrophilic asthma', '儿科', 1, 0, 0, NULL, NULL, '2024-03-02 14:23:30');
INSERT INTO `user_achievement` VALUES (21, 1, 3, 21, 'A nanobrush-shearing strategy enabling the alignment of 1D nanomaterials for synchronous electrochromic actuators and controlled growth of neural stem cells', '耳鼻咽喉头颈外科', 1, 0, 0, NULL, NULL, '2024-03-02 14:23:30');
INSERT INTO `user_achievement` VALUES (22, 1, 3, 22, 'Interfacing Perforated Eardrums with Graphene-Based Membranes for Broadband Hearing Recovery', '耳鼻咽喉头颈外科', 1, 0, 0, NULL, NULL, '2024-03-02 14:23:30');
INSERT INTO `user_achievement` VALUES (23, 1, 3, 23, 'M2 macrophage-related gene signature in chronic rhinosinusitis with nasal polyps', '耳鼻咽喉头颈外科', 1, 0, 0, NULL, NULL, '2024-03-02 14:23:30');
INSERT INTO `user_achievement` VALUES (24, 1, 3, 24, 'Prevalence, characteristics, and respiratory arousal threshold of positional obstructive sleep apnea in China: a large scale study from Shanghai Sleep Health Study cohort', '耳鼻咽喉头颈外科', 1, 0, 0, NULL, NULL, '2024-03-02 14:23:30');
INSERT INTO `user_achievement` VALUES (25, 1, 3, 25, 'A reduced form of nicotinamide riboside protects the cochlea against aminoglycoside-induced ototoxicity by SIRT1 activation', '耳鼻咽喉头颈外科', 1, 0, 0, NULL, NULL, '2024-03-02 14:23:30');

SET FOREIGN_KEY_CHECKS = 1;
