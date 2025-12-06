-- 先删除已存在的表（若需指定schema，替换为amg_department）
DROP TABLE IF EXISTS amg_department;

-- 创建amg_department表（适配部门规则，无内联注释）
CREATE TABLE amg_department (
    dep_id       VARCHAR(11)  NOT NULL,
    hq_branch_code       VARCHAR(2)  NOT NULL,
    dep_code       VARCHAR(3)  NOT NULL,
    sec_code       VARCHAR(3)  NOT NULL,
    grp_code       VARCHAR(3)  NOT NULL,
    dep_name     VARCHAR(100) NOT NULL,
    charge_user_id VARCHAR(7),
    del_flg      VARCHAR(1)   NOT NULL DEFAULT '0',
    crt_user_id  VARCHAR(7),
    crt_event_id VARCHAR(64),
    crt_date     TIMESTAMP    DEFAULT CURRENT_TIMESTAMP,
    upd_user_id  VARCHAR(7),
    upd_event_id VARCHAR(64),
    upd_date     TIMESTAMP    DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT pk_amg_department PRIMARY KEY (dep_id)
);

-- 表注释
COMMENT ON TABLE amg_department IS 'AMG部门信息表';

-- 字段注释（补充所有缺失字段，统一规范）
COMMENT ON COLUMN amg_department.dep_id IS '部门ID（11位纯数字，主键）';
COMMENT ON COLUMN amg_department.hq_branch_code IS '总部分支代码（2位）';
COMMENT ON COLUMN amg_department.dep_code IS '部门层级代码（3位）';
COMMENT ON COLUMN amg_department.sec_code IS '科室代码（3位）';
COMMENT ON COLUMN amg_department.grp_code IS '小组代码（3位）';
COMMENT ON COLUMN amg_department.dep_name IS '部门名称';
COMMENT ON COLUMN amg_department.charge_user_id IS '责任者ID（关联amg_user.user_id）';
COMMENT ON COLUMN amg_department.del_flg IS '删除标志（0：未删除，1：已删除）';
COMMENT ON COLUMN amg_department.crt_user_id IS '创建用户ID';
COMMENT ON COLUMN amg_department.crt_event_id IS '创建事件ID';
COMMENT ON COLUMN amg_department.crt_date IS '创建时间';
COMMENT ON COLUMN amg_department.upd_user_id IS '更新用户ID';
COMMENT ON COLUMN amg_department.upd_event_id IS '更新事件ID';
COMMENT ON COLUMN amg_department.upd_date IS '更新时间';