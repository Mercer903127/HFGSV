-- 插入AMG用户测试数据（修正表名，符合所有规则，新增user_pwd列）
INSERT INTO amg_user (user_id, user_pwd, f_name, p_name, dep_id, ath_id, hfg_id, del_flg, crt_user_id, crt_event_id, crt_date, upd_user_id, upd_event_id, upd_date)
VALUES 
-- 正常用户1（权限01，部门11位数字）
('U000001', '000000', 'John', 'Doe', '10000000001', '01', 'U000001@hfgcrew.com', '0', 'system', 'init', CURRENT_TIMESTAMP, 'system', 'init', CURRENT_TIMESTAMP),
-- 正常用户2（权限02，部门11位数字）
('U000002', '000000', 'Jane', 'Smith', '10000000002', '02', 'U000002@hfgcrew.com', '0', 'system', 'init', CURRENT_TIMESTAMP, 'system', 'init', CURRENT_TIMESTAMP),
-- 正常用户3（权限01，部门11位数字）
('U000003', '000000', 'Michael', 'Johnson', '10000000003', '01', 'U000003@hfgcrew.com', '0', 'system', 'init', CURRENT_TIMESTAMP, 'system', 'init', CURRENT_TIMESTAMP),
-- 逻辑删除用户（权限03，部门11位数字）
('U000004', '000000', 'Emily', 'Williams', '10000000004', '03', 'U000004@hfgcrew.com', '1', 'system', 'init', CURRENT_TIMESTAMP, 'system', 'init', CURRENT_TIMESTAMP),
-- 新创建用户（权限04，部门11位数字）
('U000005', '000000', 'David', 'Brown', '10000000005', '04', 'U000005@hfgcrew.com', '0', 'system', 'init', CURRENT_TIMESTAMP, 'system', 'init', CURRENT_TIMESTAMP),
-- 技术部门用户（权限05，部门11位数字）
('U000006', '000000', 'Lisa', 'Garcia', '10000000006', '05', 'U000006@hfgcrew.com', '0', 'system', 'init', CURRENT_TIMESTAMP, 'system', 'init', CURRENT_TIMESTAMP),
-- 财务部门用户（权限06，部门11位数字）
('U000007', '000000', 'Robert', 'Martinez', '10000000007', '06', 'U000007@hfgcrew.com', '0', 'system', 'init', CURRENT_TIMESTAMP, 'system', 'init', CURRENT_TIMESTAMP),
-- 运营部门用户（权限02，部门11位数字）
('U000008', '000000', 'Sophia', 'Hernandez', '10000000008', '02', 'U000008@hfgcrew.com', '0', 'system', 'init', CURRENT_TIMESTAMP, 'system', 'init', CURRENT_TIMESTAMP);