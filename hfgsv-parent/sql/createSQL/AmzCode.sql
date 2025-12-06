-- 删除已存在的表（若需指定schema，添加schema前缀：your_schema_name.amz_code）
DROP TABLE IF EXISTS amz_code;

-- 创建amz_code表（联合主键：code_id + value_id）
CREATE TABLE amz_code (
    code_id      VARCHAR(32)  NOT NULL,
    code_name    VARCHAR(100) NOT NULL,
    value_id     VARCHAR(32)  NOT NULL,
    value_label  VARCHAR(100) NOT NULL,
    value_seq    INT,
    del_flg      VARCHAR(1)   NOT NULL DEFAULT '0',
    crt_user_id  VARCHAR(7),
    crt_event_id VARCHAR(64),
    crt_date     TIMESTAMP    DEFAULT CURRENT_TIMESTAMP,
    upd_user_id  VARCHAR(7),
    upd_event_id VARCHAR(64),
    upd_date     TIMESTAMP    DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT pk_amz_code PRIMARY KEY (code_id, value_id)
);

-- 表注释
COMMENT ON TABLE amz_code IS 'AMZ编码字典表';

-- 字段注释
COMMENT ON COLUMN amz_code.code_id IS '编码类型ID（如权限类型、部门类型等）';
COMMENT ON COLUMN amz_code.code_name IS '编码类型名称';
COMMENT ON COLUMN amz_code.value_id IS '编码值ID';
COMMENT ON COLUMN amz_code.value_label IS '编码值标签';
COMMENT ON COLUMN amz_code.value_seq IS '编码值排序序号';
COMMENT ON COLUMN amz_code.del_flg IS '删除标志（0：未删除，1：已删除）';
COMMENT ON COLUMN amz_code.crt_user_id IS '创建用户ID（关联amg_user.user_id）';
COMMENT ON COLUMN amz_code.crt_event_id IS '创建事件ID';
COMMENT ON COLUMN amz_code.crt_date IS '创建时间';
COMMENT ON COLUMN amz_code.upd_user_id IS '更新用户ID（关联amg_user.user_id）';
COMMENT ON COLUMN amz_code.upd_event_id IS '更新事件ID';
COMMENT ON COLUMN amz_code.upd_date IS '更新时间';