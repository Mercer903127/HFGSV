DROP TABLE IF EXISTS amg_user;

CREATE TABLE amg_user (
    user_id      VARCHAR(7)  NOT NULL,
    user_pwd     VARCHAR(6)  NOT NULL,
    f_name       VARCHAR(50),
    p_name       VARCHAR(50),
    dep_id       VARCHAR(11),
    ath_id       VARCHAR(2),
    hfg_id       VARCHAR(64),
    del_flg      VARCHAR(1)  NOT NULL DEFAULT '0',
    crt_user_id  VARCHAR(7),
    crt_event_id VARCHAR(64),
    crt_date     TIMESTAMP   DEFAULT CURRENT_TIMESTAMP,
    upd_user_id  VARCHAR(7),
    upd_event_id VARCHAR(64),
    upd_date     TIMESTAMP   DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT pk_amg_user PRIMARY KEY (user_id)
);

COMMENT ON TABLE amg_user IS 'AMG用户信息表';
COMMENT ON COLUMN amg_user.user_id IS '用户ID';
COMMENT ON COLUMN amg_user.user_pwd IS '用户pwd';
COMMENT ON COLUMN amg_user.f_name IS '名（First Name）';
COMMENT ON COLUMN amg_user.p_name IS '姓（Last Name/Patronymic Name）';
COMMENT ON COLUMN amg_user.dep_id IS '部门ID（11位纯数字）';
COMMENT ON COLUMN amg_user.ath_id IS '权限ID（01-06）';
COMMENT ON COLUMN amg_user.hfg_id IS 'HFG标识（user_id@hfgcrew.com）';
COMMENT ON COLUMN amg_user.del_flg IS '删除标志（0：未删除，1：已删除）';
COMMENT ON COLUMN amg_user.crt_user_id IS '创建用户ID';
COMMENT ON COLUMN amg_user.crt_event_id IS '创建事件ID';
COMMENT ON COLUMN amg_user.crt_date IS '创建时间';
COMMENT ON COLUMN amg_user.upd_user_id IS '更新用户ID';
COMMENT ON COLUMN amg_user.upd_event_id IS '更新事件ID';
COMMENT ON COLUMN amg_user.upd_date IS '更新时间';