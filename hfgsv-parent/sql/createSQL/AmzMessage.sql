-- 删除已存在的表（若需指定schema，添加schema前缀：your_schema_name.amz_message）
DROP TABLE IF EXISTS amz_message;

-- 创建amz_message表（主键：message_id）
CREATE TABLE amz_message (
    message_id   VARCHAR(7)   NOT NULL,
    type         CHAR(1)      NOT NULL,
    message      VARCHAR(50)  NOT NULL,
    crt_user_id  VARCHAR(7),
    crt_event_id VARCHAR(64),
    crt_date     TIMESTAMP    DEFAULT CURRENT_TIMESTAMP,
    upd_user_id  VARCHAR(7),
    upd_event_id VARCHAR(64),
    upd_date     TIMESTAMP    DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT pk_amz_message PRIMARY KEY (message_id)
);

-- 表注释
COMMENT ON TABLE amz_message IS 'AMZ消息信息表';

-- 字段注释
COMMENT ON COLUMN amz_message.message_id IS '消息ID（7位，主键）';
COMMENT ON COLUMN amz_message.type IS '消息类型（1位字符，如：1-提示、2-警告、3-错误等）';
COMMENT ON COLUMN amz_message.message IS '消息内容（50位字符以内）';
COMMENT ON COLUMN amz_message.crt_user_id IS '创建用户ID（关联amg_user.user_id）';
COMMENT ON COLUMN amz_message.crt_event_id IS '创建事件ID';
COMMENT ON COLUMN amz_message.crt_date IS '创建时间';
COMMENT ON COLUMN amz_message.upd_user_id IS '更新用户ID（关联amg_user.user_id）';
COMMENT ON COLUMN amz_message.upd_event_id IS '更新事件ID';
COMMENT ON COLUMN amz_message.upd_date IS '更新时间';