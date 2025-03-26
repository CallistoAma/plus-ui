 CREATE TABLE achievement_curriculum
(
    id          bigint(0)    NOT NULL AUTO_INCREMENT COMMENT '序号',
    course_name   varchar(255)  NULL DEFAULT NULL COMMENT '课程名称',
    course_student     varchar(255)    NULL DEFAULT NULL COMMENT '授课对象',
    course_major     varchar(255)    NULL DEFAULT NULL COMMENT '授课专业',
    course_type   varchar(255)       NULL DEFAULT NULL COMMENT '课程类型',
    course_semester    varchar(255) NULL DEFAULT NULL COMMENT '授课学期',
    course_date       datetime(0) NULL  NULL COMMENT '具体日期',
    course_hour     bigint(0)       NULL DEFAULT 0 COMMENT '授课学时',
    attachment varchar(255)    NULL DEFAULT NULL COMMENT '附件',
    state    bigint(0) NULL DEFAULT 0 COMMENT '状态',
	create_dept bigint(0)    NULL DEFAULT NULL COMMENT '创建部门',
    create_time datetime(0)  NULL DEFAULT NULL COMMENT '创建时间',
    create_by   bigint(0)    NULL DEFAULT NULL COMMENT '创建人',
    update_time datetime(0)  NULL DEFAULT NULL COMMENT '更新时间',
    update_by   bigint(0)    NULL DEFAULT NULL COMMENT '更新人',
    del_flag    int(0)       NULL DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (id) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT=1 COMMENT = '课堂教学表';

CREATE TABLE achievement_extra
(
    id          	bigint(0)    	NOT NULL AUTO_INCREMENT COMMENT '序号',
    job_content   varchar(255)  NULL DEFAULT NULL COMMENT '工作内容',
    job_type     	varchar(255)  NULL DEFAULT NULL COMMENT '工作类型',
    student     	varchar(255)  NULL DEFAULT NULL COMMENT '指导学生专业、姓名及人数',
    job_measure   varchar(255)  NULL DEFAULT NULL COMMENT '周数、级别、项目数、场数',
    job_hour    	bigint(0) 		NULL DEFAULT NULL COMMENT '折算学时',
    attachment 		varchar(255)  NULL DEFAULT NULL COMMENT '附件',
    state    			bigint(0) 		NULL DEFAULT 0 COMMENT '状态',
		create_dept bigint(0)    NULL DEFAULT NULL COMMENT '创建部门',
    create_time datetime(0)  NULL DEFAULT NULL COMMENT '创建时间',
    create_by   bigint(0)    NULL DEFAULT NULL COMMENT '创建人',
    update_time datetime(0)  NULL DEFAULT NULL COMMENT '更新时间',
    update_by   bigint(0)    NULL DEFAULT NULL COMMENT '更新人',
    del_flag    int(0)       NULL DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (id) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT=1 COMMENT = '课外教学表';

CREATE TABLE achievement_other
(
    id          bigint(0)    NOT NULL AUTO_INCREMENT COMMENT '序号',
    job_type   varchar(255)  NULL DEFAULT NULL COMMENT '工作类型',
    job_content     varchar(255)    NULL DEFAULT NULL COMMENT '具体内容',
    job_time     datetime(0)    NULL DEFAULT NULL COMMENT '起止时间',
    job_contition   varchar(255)       NULL DEFAULT NULL COMMENT '履职情况',
    job_hour    bigint(0) NULL DEFAULT NULL COMMENT '折算学时',
    attachment varchar(255)    NULL DEFAULT NULL COMMENT '附件',
    state    bigint(0) NULL DEFAULT 0 COMMENT '状态',
		create_dept bigint(0)    NULL DEFAULT NULL COMMENT '创建部门',
    create_time datetime(0)  NULL DEFAULT NULL COMMENT '创建时间',
    create_by   bigint(0)    NULL DEFAULT NULL COMMENT '创建人',
    update_time datetime(0)  NULL DEFAULT NULL COMMENT '更新时间',
    update_by   bigint(0)    NULL DEFAULT NULL COMMENT '更新人',
    del_flag    int(0)       NULL DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (id) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT=1 COMMENT = '其他教学工作表';

CREATE TABLE achievement_product
(
    id          bigint(0)    NOT NULL AUTO_INCREMENT COMMENT '序号',
    product_content   varchar(255)  NULL DEFAULT NULL COMMENT '成果内容',
    product_type     varchar(255)   NULL DEFAULT NULL COMMENT '成果类型',
    product_decription     varchar(255)    NULL DEFAULT NULL COMMENT '具体描述',
    product_time   datetime(0)       NULL DEFAULT NULL COMMENT '获得时间',
    product_level    varchar(255) NULL DEFAULT NULL COMMENT '认定等级',
    attachment varchar(255)    NULL DEFAULT NULL COMMENT '附件',
    state    bigint(0) NULL DEFAULT 0 COMMENT '状态',
	create_dept bigint(0)    NULL DEFAULT NULL COMMENT '创建部门',
    create_time datetime(0)  NULL DEFAULT NULL COMMENT '创建时间',
    create_by   bigint(0)    NULL DEFAULT NULL COMMENT '创建人',
    update_time datetime(0)  NULL DEFAULT NULL COMMENT '更新时间',
    update_by   bigint(0)    NULL DEFAULT NULL COMMENT '更新人',
    del_flag    int(0)       NULL DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (id) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT=1 COMMENT = '教学成果表';