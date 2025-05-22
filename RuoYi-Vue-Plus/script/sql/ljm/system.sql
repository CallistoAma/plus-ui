use ruoyi;

insert into sys_menu values('7', '聘任管理', '0', '7', 'appointment',             null, '', 1, 0, 'M', '0', '0', '', 'star',     103, 1, sysdate(), null, null, '聘任管理');
insert into sys_menu values('9', '个人业绩', '0', '9', 'achievent',             null, '', 1, 0, 'M', '0', '0', '', 'star',     103, 1, sysdate(), null, null, '个人业绩');
insert into sys_menu values('8', '个人信息', '0', '8', 'resume',             null, '', 1, 0, 'M', '0', '0', '', 'star',     103, 1, sysdate(), null, null, '个人业绩');

insert into sys_menu values('202',  '聘任管理',   '7',   '12', 'appointment',           'system/appointment/index',     '', 1, 0, 'C', '0', '0', 'system:appointment:list',          'list',          103, 1, sysdate(), null, null, '聘任管理菜单');
insert into sys_menu values('203',  '聘任申请',   '7',   '13', 'appointmentRequest',  'system/appointmentRequest/index',     '', 1, 0, 'C', '0', '0', 'system:appointmentRequest:list',          'list',          103, 1, sysdate(), null, null, '聘任申请');
insert into sys_menu values('204',  '聘任请求',   '7',   '14', 'RequestInfo',  'system/requestInfo/index',     '', 1, 0, 'C', '0', '0', 'system:requestInfo:list',          'list',          103, 1, sysdate(), null, null, '聘任请求');
insert into sys_menu values('804',  '个人信息',   '8',   '15', 'resumeInfo',  'resume/resumeList/resumeInfo',     '', 1, 0, 'C', '0', '0', 'system:resumeInfo:list',          'list',          103, 1, sysdate(), null, null, '聘任请求');


insert into sys_menu values('905',  '获奖成果',   '9',   '15', 'award',  'achievement/award/index',     '', 1, 0, 'C', '0', '0', 'system:tenant:list',          'list',          103, 1, sysdate(), null, null, '聘任请求');

-- # insert into sys_menu values('004',  'info',   '7',   '14', 'info',  'achievement/info/index',     '', 1, 0, 'C', '0', '0', 'system:tenant:list',          'list',          103, 1, sysdate(), null, null, '聘任请求');

insert into sys_menu values('907',  '著作成果',   '9',   '16', 'book',  'achievement/book/index',     '', 1, 0, 'C', '0', '0', 'system:tenant:list',          'list',          103, 1, sysdate(), null, null, '聘任请求');
insert into sys_menu values('908',  '指南成果',   '9',   '17', 'guideline',  'achievement/guideline/index',     '', 1, 0, 'C', '0', '0', 'system:tenant:list',          'list',          103, 1, sysdate(), null, null, '聘任请求');
insert into sys_menu values('909',  '论文成果',   '9',   '18', 'paper',  'achievement/paper/index',     '', 1, 0, 'C', '0', '0', 'system:tenant:list',          'list',          103, 1, sysdate(), null, null, '聘任请求');
insert into sys_menu values('910',  '专利成果',   '9',   '19', 'patent',  'achievement/patent/index',     '', 1, 0, 'C', '0', '0', 'system:tenant:list',          'list',          103, 1, sysdate(), null, null, '聘任请求');
insert into sys_menu values('911',  '标准成果',   '9',   '20', 'standard',  'achievement/standard/index',     '', 1, 0, 'C', '0', '0', 'system:tenant:list',          'list',          103, 1, sysdate(), null, null, '聘任请求');
-- # insert into sys_menu values('004',  '论文成果',   '7',   '14', 'visualization',  'achievement/visualization/index',     '', 1, 0, 'C', '0', '0', 'system:tenant:list',          'list',          103, 1, sysdate(), null, null, '聘任请求');
