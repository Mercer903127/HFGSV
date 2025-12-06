-- 插入部门测试数据（适配字段拼接规则，指定schema则加前缀：your_schema_name.amg_department）
INSERT INTO amg_department (
    dep_id, 
    hq_branch_code, 
    dep_code, 
    sec_code, 
    grp_code, 
    dep_name, 
    charge_user_id, 
    del_flg, 
    crt_user_id, 
    crt_event_id, 
    crt_date, 
    upd_user_id, 
    upd_event_id, 
    upd_date
)
VALUES 
-- dep_id = 00(hq) + 100(dep) + 000(sec) + 000(grp) = 00100000000
('00100000000', '00', '100', '000', '000', '技术部', 'U000001', '0', 'system', 'init', CURRENT_TIMESTAMP, 'system', 'init', CURRENT_TIMESTAMP),
-- dep_id = 00(hq) + 200(dep) + 000(sec) + 000(grp) = 00200000000
('00200000000', '00', '200', '000', '000', '市场部', 'U000002', '0', 'system', 'init', CURRENT_TIMESTAMP, 'system', 'init', CURRENT_TIMESTAMP),
-- dep_id = 00(hq) + 300(dep) + 000(sec) + 000(grp) = 00300000000
('00300000000', '00', '300', '000', '000', '财务部', 'U000003', '0', 'system', 'init', CURRENT_TIMESTAMP, 'system', 'init', CURRENT_TIMESTAMP),
-- dep_id = 00(hq) + 400(dep) + 000(sec) + 000(grp) = 00400000000
('00400000000', '00', '400', '000', '000', '人力资源部', 'U000004', '1', 'system', 'init', CURRENT_TIMESTAMP, 'system', 'init', CURRENT_TIMESTAMP),
-- dep_id = 00(hq) + 500(dep) + 000(sec) + 000(grp) = 00500000000
('00500000000', '00', '500', '000', '000', '运营部', 'U000005', '0', 'system', 'init', CURRENT_TIMESTAMP, 'system', 'init', CURRENT_TIMESTAMP);