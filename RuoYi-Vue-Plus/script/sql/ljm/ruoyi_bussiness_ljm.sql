-- CREATE DATABASE IF NOT EXISTS ruoyi;
use ruoyi;
drop table `appointment_positions`;
CREATE TABLE `appointment_positions` (
                                         `position_id` INT AUTO_INCREMENT PRIMARY KEY,  -- 职位 id，自增主键
                                         `unit_name` VARCHAR(255),  -- 单位名称
                                         `job_category` VARCHAR(255),  -- 岗位类别，专任教师
                                         `job_name` VARCHAR(255) ,  -- 岗位名称： 教授/副教授/助理教授 (0|1|2)
                                         position_name INT , -- 系（所、平台、流动站）
                                         dept_id     bigint(0)    NULL DEFAULT NULL COMMENT '部门id',
                                         `talent_program` VARCHAR(255), -- 岗位编码
                                         `discipline` VARCHAR(255),  -- 研究方向
                                         `contact_person` VARCHAR(255),  -- 联系人，最大长度 255
                                         `contact_info` VARCHAR(255),  -- 联系方式，最大长度 255
                                         `creation_time` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,  -- 创建时间，默认为当前时间戳
                                         `deadline` TIMESTAMP,  -- 截止时间
                                         `job_requirements` TEXT,  -- 岗位要求，使用 TEXT 类型存储较长的文本内容
                                         `educational_requirements` VARCHAR(255), -- 学历要求
                                         `degree_requirements` VARCHAR(255), -- 学位要求
                                         `apply_way` VARCHAR(255), -- 应聘方式
                                         `other` VARCHAR(255), -- 备注
                                         `ext1` VARCHAR(255), -- 额外
                                         `ext2` VARCHAR(255), -- 额外
                                         create_by         bigint(20)      default null               comment '创建者',
                                         create_time       datetime                                   comment '创建时间',
                                         update_by         bigint(20)      default null               comment '更新者',
                                         update_time       datetime                                   comment '更新时间',
                                         del_flag    int(0)       NULL DEFAULT 0 COMMENT '删除标志'
);

-- 插入第一条数据
INSERT INTO `appointment_positions` (`unit_name`, `job_category`, `job_name`, position_name,`dept_id`, `talent_program`, `discipline`, `contact_person`, `contact_info`, `deadline`, `job_requirements`, `create_by`, `create_time`, `update_by`, `update_time`, `del_flag`)
VALUES
    ('医学院', '人才项目岗位', '南强拔尖人才',1, 101, '青年人才计划', '临床医学', '张三', '13800138000', '2025-03-31 23:59:59', '具有博士学位;自然科学、工程技术领域A类申报人一般应在1983年1月1日以后出生、B类申报人一般应在1988年1月1日以后出生，人文社会科学领域A类申报人一般应在1978年1月1日以后出生、B类申报人一般应在1983年1月1日后出生', 1, '2025-02-15 10:00:00', 1, '2025-02-15 10:00:00', 0);

-- 插入第二条数据
INSERT INTO `appointment_positions` (`unit_name`, `job_category`, `job_name`, position_name,`dept_id`, `talent_program`, `discipline`, `contact_person`, `contact_info`, `deadline`, `job_requirements`, `create_by`, `create_time`, `update_by`, `update_time`, `del_flag`)
VALUES
    ('医学院', '人才项目岗位', '南强拔尖人才', 1, 102, '高端人才计划', '基础医学', '李四', '13900139000', '2025-04-15 23:59:59', 'A类申报人一般应是近五年获批的高层次青年人才', 2, '2025-02-15 11:00:00', 2, '2025-02-15 11:00:00', 0);

-- 插入第三条数据
INSERT INTO `appointment_positions` (`unit_name`, `job_category`, `job_name`, position_name,`dept_id`, `talent_program`, `discipline`, `contact_person`, `contact_info`, `deadline`, `job_requirements`, `create_by`, `create_time`, `update_by`, `update_time`, `del_flag`)
VALUES
    ('医学院', '人才项目岗位', '南强拔尖人才', 1, 103, '南强', '口腔学', '王五', '13700137000', '2025-04-01 23:59:59', 'B类申报人应具有突出的创新能力和发展潜力，学术研究方向具有鲜明特色;在本学科领域顶尖期刊发表过高水平学术论文，或在本学科领域一流期刊发表过一系列学术论文', 3, '2025-02-15 12:00:00', 3, '2025-02-15 12:00:00', 0);



-- 创建聘任表
CREATE TABLE appointment_table (
    -- 聘任表id，主键，自增
                                   appointment_id INT AUTO_INCREMENT PRIMARY KEY,
    -- 申请的职位id
                                   position_id INT,
--   申请的岗位名称
                                   position_name VARCHAR(255),
    -- 聘任类型（新聘等）
                                   appointment_type VARCHAR(255),
    -- 职位类型（教授，副教授）
                                   positionment_type VARCHAR(255),
    -- 用户id
                                   user_id BIGINT,
                                   user_name VARCHAR(255),
    -- 教学工作量id
                                   teaching_workload_id INT,
    -- 成果表id
                                   achievement_id INT,
    -- 自我评价表id
                                   self_evaluation_id INT,
    -- 申请人承诺表id
                                   applicant_commitment_id INT,
    -- 医院资格审核表id
                                   hospital_qualification_review_id INT,
    -- 教务审核表id
                                   teaching_affairs_review_id INT,
    -- 医院推荐表id
                                   hospital_recommendation_id INT,
                                   status INT,
                                   standby1 INT,
                                   standby2 VARCHAR(255),
    -- 预留字段，使用 JSON 类型
                                   reserved_field JSON,
                                   create_by         bigint(20)      default null               comment '创建者',
                                   create_time       datetime                                   comment '创建时间',
                                   update_by         bigint(20)      default null               comment '更新者',
                                   update_time       datetime                                   comment '更新时间',
                                   del_flag    int(0)       NULL DEFAULT 0 COMMENT '删除标志'
);

-- 为 position_id 添加索引
CREATE INDEX idx_position_id ON appointment_table (position_id);

-- 为 user_id 添加索引
CREATE INDEX idx_user_id ON appointment_table (user_id);

-- 创建 person_info 的表
drop table person_info;
CREATE TABLE person_info (
    -- 自增主键，用于唯一标识每条记录
                             id INT AUTO_INCREMENT PRIMARY KEY,
    -- 用户id
                             userid INT,
    -- 职位id
                             positionid INT,
    -- 姓名，最长 255 个字符
                             name VARCHAR(255)  DEFAULT '',
    -- 性别，最长 10 个字符
                             gender VARCHAR(10)  DEFAULT '',
    -- 国籍，最长 255 个字符
                             nationality VARCHAR(255)  DEFAULT '',
    -- 出生日期，可以为空
                             birthDate DATE,
    -- 籍贯，最长 255 个字符
                             nativePlace VARCHAR(255)  DEFAULT '',
    -- 身份证号，最长 255 个字符
                             idNumber VARCHAR(255)  DEFAULT '',
    -- 民族，最长 255 个字符
                             ethnicity VARCHAR(255)  DEFAULT '',
    -- 政治面貌，最长 255 个字符
                             politicalStatus VARCHAR(255)  DEFAULT '',
    -- 毕业院校，最长 255 个字符
                             graduatedSchool VARCHAR(255)  DEFAULT '',
    -- 最高学历，最长 255 个字符
                             highestEducation VARCHAR(255)  DEFAULT '',
    -- 最高学位，最长 255 个字符
                             highestDegree VARCHAR(255)  DEFAULT '',
    -- 专业，最长 255 个字符
                             major VARCHAR(255)  DEFAULT '',
    -- 联系电话，最长 20 个字符
                             contactPhone VARCHAR(20)  DEFAULT '',
    -- 邮箱，最长 255 个字符
                             email VARCHAR(255)  DEFAULT '',
    -- 部门，最长 255 个字符
                             department VARCHAR(255)  DEFAULT '',
    -- 地址，最长 255 个字符
                             address VARCHAR(255)  DEFAULT '',
    -- 行政职务，最长 255 个字符
                             administrativePosition VARCHAR(255)  DEFAULT '',
    -- 专业技术职务，最长 255 个字符
                             professionalPosition VARCHAR(255)  DEFAULT '',
    -- 入职日期，可以为空
                             startDate DATE,
    -- 是否有职称，默认为 false
                             hasTeachingTitle BOOLEAN  DEFAULT false,
    -- 职称，最长 255 个字符
                             teachingTitle VARCHAR(255)  DEFAULT '',
    -- 职称获取信息，最长 255 个字符
                             titleObtainedInfo VARCHAR(255)  DEFAULT '',
    -- 是否有教师资格证，默认为 false
                             hasTeacherCertificate BOOLEAN  DEFAULT false,
    -- 是否有培训证书，默认为 false
                             hasTrainingCertificate BOOLEAN  DEFAULT false,
                             -- 状态
                             status INT,
                             extJson JSON,
                             standby1 VARCHAR(255),
                             createBy         bigint(20)      default null               comment '创建者',
                             createTime       datetime                                   comment '创建时间',
                             updateBy         bigint(20)      default null               comment '更新者',
                             updateTime       datetime                                   comment '更新时间',
                             delFlag    int(0)       NULL DEFAULT 0 COMMENT '删除标志',

    -- 新增字段
                             `user_id`             bigint(0) NULL DEFAULT NULL COMMENT '用户id',
                             `birth`               varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '出生年月',
                             `organization`        varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '所在单位',
                             `position`            varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '专业技术职务',
                             `title`               varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '职称',
                             `telephone`           varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '联系电话',
                             `signature_oss_id`    bigint(0) NULL DEFAULT NULL COMMENT '电子签名文件id',
                             `is_gcp`              int(0) UNSIGNED NULL DEFAULT NULL COMMENT '是否获取GCP证书\r\n0-否\r\n1-是',
                             `gcp_oss_id`          bigint(0) NULL DEFAULT NULL COMMENT 'GCP证书文件id',
                             `is_gcp_train`        int(0) UNSIGNED NULL DEFAULT NULL COMMENT '参加GCP知识培训\r\n0-否\r\n1-是',
                             `gcp_train_type`      int(0) UNSIGNED NULL DEFAULT NULL COMMENT 'gcp培训情况\r\n0-NMPA培训\r\n1-院内培训\r\n2-其他',
                             `postcode`            varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '邮编',
                             `research_direction`  varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '研究方向',
                             `edu_experience`      json NULL COMMENT '教育经历',
                             `work_experience`     json NULL COMMENT '工作经历',
                             `clinical_experience` json NULL COMMENT '临床研究经历',
                             `award`               json NULL COMMENT '获奖',
                             `academic_position`   json NULL COMMENT '学术任职',
                             createUser   varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
                             modifyTime   datetime(0) NULL DEFAULT NULL COMMENT '修改时间',
                             modifyUser   varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户'
);


-- 创建表，假设表名为 self
CREATE TABLE IF NOT EXISTS self_appraise (
    -- 自增主键，用于唯一标识每条记录
                                         id INT AUTO_INCREMENT PRIMARY KEY,
                                         userid INT,
    -- 职位id
                                         positionid INT,
    -- 思想政治与师德师风情况，使用 TEXT 类型可存储较长文本
                                         politicalAndEducation TEXT,
    -- 学术水平与业务能力情况，使用 TEXT 类型可存储较长文本
                                         academicExpertise TEXT,
    -- 研究计划情况，使用 TEXT 类型可存储较长文本
                                         researchPlan TEXT  ,
    -- 预期目标情况，使用 TEXT 类型可存储较长文本
                                         expectedGoals TEXT  ,
                                         status INT,
                                         extJson JSON,
                                         standby1 VARCHAR(255),
                                         createBy         bigint(20)      default null               comment '创建者',
                                         createTime       datetime                                   comment '创建时间',
                                         updateBy         bigint(20)      default null               comment '更新者',
                                         updateTime       datetime                                   comment '更新时间',
                                         delFlag    int(0)       NULL DEFAULT 0 COMMENT '删除标志'
);
-- 创建

CREATE TABLE IF NOT EXISTS promise (
    -- 自增主键，用于唯一标识每条记录
                                            id INT AUTO_INCREMENT PRIMARY KEY,
                                            userid INT,
                                            positionid INT,
    -- 申请人姓名，最长 255 个字符
                                            applicant VARCHAR(255)  DEFAULT '',
    -- 申请的职称，最长 255 个字符
                                            appliedTitle VARCHAR(255)  DEFAULT '',
    -- 申请的学科，最长 255 个字符
                                            appliedSubject VARCHAR(255)  DEFAULT '',
    -- 是否接受较低职称，使用布尔类型存储
                                            canAcceptLowerTitle BOOLEAN,
    -- 申请人签名，最长 255 个字符
                                            applicantSignature VARCHAR(255)  DEFAULT '',
    -- 申请日期，使用日期类型存储
                                            applicationDate DATE,
                                            status INT,
                                            extJson JSON,
                                            standby1 VARCHAR(255),
                                            standby2 VARCHAR(255),
                                            createBy         bigint(20)      default null               comment '创建者',
                                            createTime       datetime                                   comment '创建时间',
                                            updateBy         bigint(20)      default null               comment '更新者',
                                            updateTime       datetime                                   comment '更新时间',
                                            delFlag    int(0)       NULL DEFAULT 0 COMMENT '删除标志'
);

-- 业绩成果表
CREATE TABLE achievement_info (
    -- id 字段，作为主键，自增整数类型
                                  id INT AUTO_INCREMENT PRIMARY KEY,
                                  userid INT,
                                  positionid INT,
    -- 获奖成果，使用 JSON 类型存储相关数据
                                  award_achievements JSON,
    -- 项目课题，使用 JSON 类型存储相关数据
                                  project_topics JSON,
    -- 论文著作，使用 JSON 类型存储相关数据
                                  papers_works JSON,
    -- 平台建设，使用 JSON 类型存储相关数据
                                  platform_construction JSON,
    -- 知识产权，使用 JSON 类型存储相关数据
                                  intellectual_property JSON,
    -- 学会任职，使用 JSON 类型存储相关数据
                                  society_positions JSON,
    -- 重要科研成果，使用 JSON 类型存储相关数据
                                  important_scientific_achievements JSON,
                                  other_info JSON,
                                      status INT,
                                  extJson JSON,
                                  standby1 VARCHAR(255),
                                  standby2 VARCHAR(255),
                                  create_by         bigint(20)      default null               comment '创建者',
                                  create_time       datetime                                   comment '创建时间',
                                  update_by         bigint(20)      default null               comment '更新者',
                                  update_Time       datetime                                   comment '更新时间',
                                  del_flag    int(0)       NULL DEFAULT 0 COMMENT '删除标志'
);

-- 教学成果表成果表
CREATE TABLE teach_info (
    -- id 字段，作为主键，自增整数类型
                                  id INT AUTO_INCREMENT PRIMARY KEY,
                                  userid BIGINT,
                                  positionid INT,
    -- 课堂教学，使用 JSON 类型存储相关数据
                                  info1 JSON,
    -- 课堂内教学，使用 JSON 类型存储相关数据
                                  info2 JSON,
    -- 其他教学，使用 JSON 类型存储相关数据
                                  info3 JSON,
                                  status INT,
                                  extJson JSON,
                                  standby1 VARCHAR(255),
                                  standby2 VARCHAR(255),
                                  create_by         bigint(20)      default null               comment '创建者',
                                  create_time       datetime                                   comment '创建时间',
                                  update_by         bigint(20)      default null               comment '更新者',
                                  update_Time       datetime                                   comment '更新时间',
                                  del_flag    int(0)       NULL DEFAULT 0 COMMENT '删除标志'
);

/**
  简历（个人信息）表
 */
drop table resume;
CREATE TABLE `resume`
(
    -- 自增主键，用于唯一标识每条记录
    id INT,
    -- 用户id
    userid INT,
    -- 职位id
    positionid INT,
    -- 姓名，最长 255 个字符
    name VARCHAR(255)  DEFAULT '',
    -- 性别，最长 10 个字符
    gender VARCHAR(10)  DEFAULT '',
    -- 国籍，最长 255 个字符
    nationality VARCHAR(255)  DEFAULT '',
    -- 出生日期，可以为空
    birthDate DATE,
    -- 籍贯，最长 255 个字符
    nativePlace VARCHAR(255)  DEFAULT '',
    -- 身份证号，最长 255 个字符
    idNumber VARCHAR(255)  DEFAULT '',
    -- 民族，最长 255 个字符
    ethnicity VARCHAR(255)  DEFAULT '',
    -- 政治面貌，最长 255 个字符
    politicalStatus VARCHAR(255)  DEFAULT '',
    -- 毕业院校，最长 255 个字符
    graduatedSchool VARCHAR(255)  DEFAULT '',
    -- 最高学历，最长 255 个字符
    highestEducation VARCHAR(255)  DEFAULT '',
    -- 最高学位，最长 255 个字符
    highestDegree VARCHAR(255)  DEFAULT '',
    -- 专业，最长 255 个字符
    major VARCHAR(255)  DEFAULT '',
    -- 联系电话，最长 20 个字符
    contactPhone VARCHAR(20)  DEFAULT '',
    -- 邮箱，最长 255 个字符
    email VARCHAR(255)  DEFAULT '',
    -- 部门，最长 255 个字符
    department VARCHAR(255)  DEFAULT '',
    -- 地址，最长 255 个字符
    address VARCHAR(255)  DEFAULT '',
    -- 行政职务，最长 255 个字符
    administrativePosition VARCHAR(255)  DEFAULT '',
    -- 专业技术职务，最长 255 个字符
    professionalPosition VARCHAR(255)  DEFAULT '',
    -- 入职日期，可以为空
    startDate DATE,
    -- 是否有职称，默认为 false
    hasTeachingTitle BOOLEAN  DEFAULT false,
    -- 职称，最长 255 个字符
    teachingTitle VARCHAR(255)  DEFAULT '',
    -- 职称获取信息，最长 255 个字符
    titleObtainedInfo VARCHAR(255)  DEFAULT '',
    -- 是否有教师资格证，默认为 false
    hasTeacherCertificate BOOLEAN  DEFAULT false,
    -- 是否有培训证书，默认为 false
    hasTrainingCertificate BOOLEAN  DEFAULT false,
    -- 状态
    status INT,
    extJson JSON,
    standby1 VARCHAR(255),
    createBy         bigint(20)      default null               comment '创建者',
    createTime       datetime                                   comment '创建时间',
    updateBy         bigint(20)      default null               comment '更新者',
    updateTime       datetime                                   comment '更新时间',
    delFlag    int(0)       NULL DEFAULT 0 COMMENT '删除标志',

    -- 新增字段
    `user_id`             bigint(0) NULL DEFAULT NULL COMMENT '用户id',
    `birth`               varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '出生年月',
    `organization`        varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '所在单位',
    `position`            varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '专业技术职务',
    `title`               varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '职称',
    `telephone`           varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '联系电话',
    `signature_oss_id`    bigint(0) NULL DEFAULT NULL COMMENT '电子签名文件id',
    `is_gcp`              int(0) UNSIGNED NULL DEFAULT NULL COMMENT '是否获取GCP证书\r\n0-否\r\n1-是',
    `gcp_oss_id`          bigint(0) NULL DEFAULT NULL COMMENT 'GCP证书文件id',
    `is_gcp_train`        int(0) UNSIGNED NULL DEFAULT NULL COMMENT '参加GCP知识培训\r\n0-否\r\n1-是',
    `gcp_train_type`      int(0) UNSIGNED NULL DEFAULT NULL COMMENT 'gcp培训情况\r\n0-NMPA培训\r\n1-院内培训\r\n2-其他',
    `postcode`            varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '邮编',
    `research_direction`  varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '研究方向',
    `edu_experience`      json NULL COMMENT '教育经历',
    `work_experience`     json NULL COMMENT '工作经历',
    `clinical_experience` json NULL COMMENT '临床研究经历',
    `award`               json NULL COMMENT '获奖',
    `academic_position`   json NULL COMMENT '学术任职',
    createUser   varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
    modifyTime   datetime(0) NULL DEFAULT NULL COMMENT '修改时间',
    modifyUser   varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
    create_dept        bigint(20)                       comment '创建部门',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;


CREATE TABLE `ach_edit_history` (
                                    `id` bigint NOT NULL AUTO_INCREMENT,
                                    `table_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
                                    `row_id` bigint DEFAULT NULL,
                                    `editor_id` bigint DEFAULT NULL,
                                    `editor_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
                                    `operation` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
                                    `record_status` tinyint(1) DEFAULT NULL,
                                    `changed_data` json DEFAULT NULL,
                                    `edit_time` datetime DEFAULT NULL,
                                    `cost_ms` bigint DEFAULT NULL,
                                    PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=1915310009157619714 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci ROW_FORMAT=DYNAMIC

CREATE TABLE `ach_guideline` (
                                 `id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
                                 `type` varchar(255) COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '类型',
                                 `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
                                 `author` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
                                 `author_json` json DEFAULT NULL,
                                 `organization` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
                                 `periodical` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
                                 `year` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
                                 `named_author` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
                                 `primary_society` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
                                 `secondary_society` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
                                 `research_group` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
                                 `url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
                                 `replaced_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
                                 `replaced_year` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
                                 `claim_state` int DEFAULT '0',
                                 `file` bigint DEFAULT NULL,
                                 PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC
