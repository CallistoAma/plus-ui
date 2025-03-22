-- 菜单 SQL
insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1896375596191141890, '考核', '1896351311665909761', '1', 'manage', 'assess/manage/index', 1, 0, 'C', '0', '0', 'assess:manage:list', '#', 103, 1, sysdate(), null, null, '考核菜单');

-- 按钮 SQL
insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1896375596191141891, '考核查询', 1896375596191141890, '1',  '#', '', 1, 0, 'F', '0', '0', 'assess:manage:query',        '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1896375596191141892, '考核新增', 1896375596191141890, '2',  '#', '', 1, 0, 'F', '0', '0', 'assess:manage:add',          '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1896375596191141893, '考核修改', 1896375596191141890, '3',  '#', '', 1, 0, 'F', '0', '0', 'assess:manage:edit',         '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1896375596191141894, '考核删除', 1896375596191141890, '4',  '#', '', 1, 0, 'F', '0', '0', 'assss:manage:remove',       '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1896375596191141895, '考核导出', 1896375596191141890, '5',  '#', '', 1, 0, 'F', '0', '0', 'assess:manage:export',       '#', 103, 1, sysdate(), null, null, '');

-- 菜单 SQL
insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1893584701104369666, '课堂教学', '1892360832137822210', '1', 'curriculum', 'achievement/curriculum/index', 1, 0, 'C', '0', '0', 'achievement:curriculum:list', '#', 103, 1, sysdate(), null, null, '课堂教学菜单');

-- 按钮 SQL
insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1893584701104369667, '课堂教学查询', 1893584701104369666, '1',  '#', '', 1, 0, 'F', '0', '0', 'achievement:curriculum:query',        '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1893584701104369668, '课堂教学新增', 1893584701104369666, '2',  '#', '', 1, 0, 'F', '0', '0', 'achievement:curriculum:add',          '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1893584701104369669, '课堂教学修改', 1893584701104369666, '3',  '#', '', 1, 0, 'F', '0', '0', 'achievement:curriculum:edit',         '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1893584701104369670, '课堂教学删除', 1893584701104369666, '4',  '#', '', 1, 0, 'F', '0', '0', 'achievement:curriculum:remove',       '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1893584701104369671, '课堂教学导出', 1893584701104369666, '5',  '#', '', 1, 0, 'F', '0', '0', 'achievement:curriculum:export',       '#', 103, 1, sysdate(), null, null, '');

-- 菜单 SQL
insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1893835276337328129, '课外教学', '1892360832137822210', '1', 'extracurricular', 'achievement/extracurricular/index', 1, 0, 'C', '0', '0', 'achievement:extracurricular:list', '#', 103, 1, sysdate(), null, null, '课外教学菜单');

-- 按钮 SQL
insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1893835276337328130, '课外教学查询', 1893835276337328129, '1',  '#', '', 1, 0, 'F', '0', '0', 'achievement:extracurricular:query',        '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1893835276337328131, '课外教学新增', 1893835276337328129, '2',  '#', '', 1, 0, 'F', '0', '0', 'achievement:extracurricular:add',          '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1893835276337328132, '课外教学修改', 1893835276337328129, '3',  '#', '', 1, 0, 'F', '0', '0', 'achievement:extracurricular:edit',         '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1893835276337328133, '课外教学删除', 1893835276337328129, '4',  '#', '', 1, 0, 'F', '0', '0', 'achievement:extracurricular:remove',       '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1893835276337328134, '课外教学导出', 1893835276337328129, '5',  '#', '', 1, 0, 'F', '0', '0', 'achievement:extracurricular:export',       '#', 103, 1, sysdate(), null, null, '');

-- 菜单 SQL
insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1893835282553286658, '其他教学工作', '1892360832137822210', '1', 'other', 'achievement/other/index', 1, 0, 'C', '0', '0', 'achievement:other:list', '#', 103, 1, sysdate(), null, null, '其他教学工作菜单');

-- 按钮 SQL
insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1893835282553286659, '其他教学工作查询', 1893835282553286658, '1',  '#', '', 1, 0, 'F', '0', '0', 'achievement:other:query',        '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1893835282553286660, '其他教学工作新增', 1893835282553286658, '2',  '#', '', 1, 0, 'F', '0', '0', 'achievement:other:add',          '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1893835282553286661, '其他教学工作修改', 1893835282553286658, '3',  '#', '', 1, 0, 'F', '0', '0', 'achievement:other:edit',         '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1893835282553286662, '其他教学工作删除', 1893835282553286658, '4',  '#', '', 1, 0, 'F', '0', '0', 'achievement:other:remove',       '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1893835282553286663, '其他教学工作导出', 1893835282553286658, '5',  '#', '', 1, 0, 'F', '0', '0', 'achievement:other:export',       '#', 103, 1, sysdate(), null, null, '');

-- 菜单 SQL
insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1893835290212085761, '教学成果', '1892360832137822210', '1', 'product', 'achievement/product/index', 1, 0, 'C', '0', '0', 'achievement:product:list', '#', 103, 1, sysdate(), null, null, '教学成果菜单');

-- 按钮 SQL
insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1893835290212085762, '教学成果查询', 1893835290212085761, '1',  '#', '', 1, 0, 'F', '0', '0', 'achievement:product:query',        '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1893835290212085763, '教学成果新增', 1893835290212085761, '2',  '#', '', 1, 0, 'F', '0', '0', 'achievement:product:add',          '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1893835290212085764, '教学成果修改', 1893835290212085761, '3',  '#', '', 1, 0, 'F', '0', '0', 'achievement:product:edit',         '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1893835290212085765, '教学成果删除', 1893835290212085761, '4',  '#', '', 1, 0, 'F', '0', '0', 'achievement:product:remove',       '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1893835290212085766, '教学成果导出', 1893835290212085761, '5',  '#', '', 1, 0, 'F', '0', '0', 'achievement:product:export',       '#', 103, 1, sysdate(), null, null, '');

