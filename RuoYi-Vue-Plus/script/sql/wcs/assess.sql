CREATE TABLE IF NOT EXISTS assess_table
(
    id          bigint(0)    NOT NULL AUTO_INCREMENT COMMENT '序号',
    assess_type   bigint(0)  NULL DEFAULT NULL COMMENT '考核类型',
    start_date       datetime(0) NULL  NULL COMMENT '开始日期',
    end_date       datetime(0) NULL  NULL COMMENT '截止日期',
    assess_state	bigint(0) NULL NULL COMMENT '考核提交状态',
	  create_dept bigint(0)    NULL DEFAULT NULL COMMENT '创建部门',
    create_time datetime(0)  NULL DEFAULT NULL COMMENT '创建时间',
    create_by   bigint(0)    NULL DEFAULT NULL COMMENT '创建人',
    update_time datetime(0)  NULL DEFAULT NULL COMMENT '更新时间',
    update_by   bigint(0)    NULL DEFAULT NULL COMMENT '更新人',
    del_flag    int(0)       NULL DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (id) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT=1 COMMENT = '考核表';

ALTER TABLE assess_table 
ADD COLUMN assess_name VARCHAR(255) NOT NULL COMMENT '考核名称'
AFTER id;

-- DROP TABLE assess_user;

CREATE TABLE IF NOT EXISTS assess_detail
(
    id          bigint(0)    NOT NULL AUTO_INCREMENT COMMENT '序号',
    assess_id   bigint(0)  NULL DEFAULT NULL COMMENT '考核序号',
    user_id     bigint(0)    NULL DEFAULT NULL COMMENT '用户序号',
    assess_status    bigint(0) NULL DEFAULT 0 COMMENT '考核状态',
		person_info_id		bigint(0) NULL DEFAULT NULL COMMENT '个人信息表',
		teach_id		bigint(0) NULL DEFAULT NULL COMMENT '教学工作量表',
		achievement_id		bigint(0) NULL DEFAULT NULL COMMENT '成果表',
		assess_self_appraise_id bigint(0) NULL DEFAULT NULL COMMENT '自我评价表',
	  create_dept bigint(0)    NULL DEFAULT NULL COMMENT '创建部门',
    create_time datetime(0)  NULL DEFAULT NULL COMMENT '创建时间',
    create_by   bigint(0)    NULL DEFAULT NULL COMMENT '创建人',
    update_time datetime(0)  NULL DEFAULT NULL COMMENT '更新时间',
    update_by   bigint(0)    NULL DEFAULT NULL COMMENT '更新人',
    del_flag    int(0)       NULL DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (id) USING BTREE,
	CONSTRAINT fk_assess FOREIGN KEY (assess_id) REFERENCES assess_table(id) ON DELETE CASCADE ON UPDATE CASCADE,
    CONSTRAINT fk_user FOREIGN KEY (user_id) REFERENCES sys_user(user_id) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE = InnoDB AUTO_INCREMENT=1 COMMENT = '考核填写表';

-- 为 assess_id 添加索引
CREATE INDEX idx_assess_id ON assess_detail (assess_id);

-- 为 user_id 添加索引
CREATE INDEX idx_user_id ON assess_detail (user_id);

CREATE TABLE IF NOT EXISTS user_info  (
  id bigint NOT NULL,
	user_id bigint NOT NULL,
  organization varchar(255) NOT NULL,
  staffId int NULL,
  name varchar(255) NULL,
  gender bigint NULL,
  jobTitle varchar(255) NULL,
  PRIMARY KEY (`id`)
) ENGINE = InnoDB AUTO_INCREMENT=1 COMMENT = '考核用户信息表';

ALTER TABLE user_info ADD CONSTRAINT fk_user_id FOREIGN KEY (`user_id`) REFERENCES `sys_user` (`user_id`) ON DELETE CASCADE ON UPDATE CASCADE;

INSERT INTO user_info (id, user_id,organization,staffId,name,gender,jobTitle) VALUES (1, 1, '厦门大学附属成功医院',2124124,'疯狂的狮子Li',0,'教授');

INSERT INTO user_info (id, user_id,organization,staffId,name,gender,jobTitle) VALUES (2, 3, '厦门大学附属成功医院',2122134,'本部门及以下 密码666666',0,'教授');

INSERT INTO user_info (id, user_id,organization,staffId,name,gender,jobTitle) VALUES (3, 4, '厦门大学附属成功医院',2124124,'仅本人 密码666666',1,'教授');


CREATE TABLE IF NOT EXISTS assess_person_info (
    	
                                         id          bigint(0)    NOT NULL AUTO_INCREMENT COMMENT 'id' PRIMARY KEY,
																				 
                                         userid 		 bigint(0)    NULL DEFAULT NULL COMMENT '用户id',
																				 
																				 assessid 		 bigint(0)    NULL DEFAULT NULL COMMENT '考核id',
																				 
                                         organization VARCHAR(255) NULL DEFAULT NULL COMMENT '单位',
    
                                         department VARCHAR(255)  NULL DEFAULT NULL COMMENT '科室',
    
                                         name VARCHAR(255) NULL DEFAULT NULL COMMENT '姓名',
																				 
																				 gender    BIGINT(0) NULL DEFAULT NULL COMMENT '性别',
																				 
																				 birth    DATETIME(0) NULL DEFAULT NULL COMMENT '出生日期',
																			
																					teaching_position    VARCHAR(255) NULL DEFAULT NULL COMMENT '受聘临床教师职务',
																				 	
																					title    VARCHAR(255) NULL DEFAULT NULL COMMENT '医疗职称',
																				 
																				 administrative_position    VARCHAR(255) NULL DEFAULT NULL COMMENT '党政职务',
																				 
																				 contract_term    DATETIME(0) NULL DEFAULT NULL COMMENT '合同期限',
																				 
																				 overseas_or_external_secondment    VARCHAR(255) NULL DEFAULT NULL COMMENT '出境或外派挂职等（6个月以上）',
																				 
																				if_disciplinary_action  INT NULL DEFAULT NULL COMMENT '本聘期内是否受过各类处分',
																				 
																					result    VARCHAR(255) NULL DEFAULT NULL COMMENT '本聘期医院年度考核结果',
																					
                                         createBy         bigint(20)      default null               comment '创建者',
                                         createTime       datetime                                   comment '创建时间',
                                         updateBy         bigint(20)      default null               comment '更新者',
                                         updateTime       datetime                                   comment '更新时间',
                                         delFlag    int(0)       NULL DEFAULT 0 COMMENT '删除标志'
);

-- 业绩成果表
CREATE TABLE IF NOT EXISTS assess_achievement_info (
    -- id 字段，作为主键，自增整数类型
                                  id INT AUTO_INCREMENT PRIMARY KEY,
                                  userid INT,
                                  assessid INT,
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
                                  createBy         bigint(20)      default null               comment '创建者',
                                  createTime       datetime                                   comment '创建时间',
                                  updateBy         bigint(20)      default null               comment '更新者',
                                  updateTime       datetime                                   comment '更新时间',
                                  delFlag    int(0)       NULL DEFAULT 0 COMMENT '删除标志'
);

-- 教学成果表成果表
CREATE TABLE IF NOT EXISTS assess_teach_info (
    -- id 字段，作为主键，自增整数类型
                                  id INT AUTO_INCREMENT PRIMARY KEY,
                                  userid INT,
                                  assessid INT,
    -- 课堂教学，使用 JSON 类型存储相关数据
                                  info1 JSON,
    -- 课堂内教学，使用 JSON 类型存储相关数据
                                  info2 JSON,
    -- 其他教学，使用 JSON 类型存储相关数据
                                  info3 JSON,
                                  createBy         bigint(20)      default null               comment '创建者',
                                  createTime       datetime                                   comment '创建时间',
                                  updateBy         bigint(20)      default null               comment '更新者',
                                  updateTime       datetime                                   comment '更新时间',
                                  delFlag    int(0)       NULL DEFAULT 0 COMMENT '删除标志'
);



-- 自我评价表
CREATE TABLE IF NOT EXISTS assess_self_appraise (
	
                                         id          bigint(0)    NOT NULL AUTO_INCREMENT COMMENT 'id' PRIMARY KEY,
																				 
                                         userid 		 bigint(0)    NULL DEFAULT NULL COMMENT '用户id',
																				 
																				 assessid 		 bigint(0)    NULL DEFAULT NULL COMMENT '考核id',
																				 
                                         politicalAndEducation TEXT NULL DEFAULT NULL COMMENT '思想政治与师德师风情况',
    
                                         researchAndVolutary TEXT  NULL DEFAULT NULL COMMENT '教学科研、社会服务和继续教育等情况',
    
                                         newPlan TEXT NULL DEFAULT NULL COMMENT '新一聘期教学科研工作计划',
																				 
																				 `signature_oss_id`    bigint(0) NULL DEFAULT NULL COMMENT '电子签名文件id',

                                         createBy         bigint(20)      default null               comment '创建者',
                                         createTime       datetime                                   comment '创建时间',
                                         updateBy         bigint(20)      default null               comment '更新者',
                                         updateTime       datetime                                   comment '更新时间',
                                         delFlag    int(0)       NULL DEFAULT 0 COMMENT '删除标志'
) ENGINE = InnoDB AUTO_INCREMENT=1 COMMENT = '考核个人评价表';
-- 创建