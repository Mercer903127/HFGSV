DROP TABLE IF EXISTS amz_authority;

CREATE TABLE amz_authority (
    event_id      VARCHAR(12)  NOT NULL,
    ath_id        VARCHAR(2)   NOT NULL,
    crt_user_id   VARCHAR(7),
    crt_event_id  VARCHAR(64),
    crt_date      TIMESTAMP    DEFAULT CURRENT_TIMESTAMP,
    upd_user_id   VARCHAR(7),
    upd_event_id  VARCHAR(64),
    upd_date      TIMESTAMP    DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT pk_amz_authority PRIMARY KEY (event_id, ath_id)
);

COMMENT ON TABLE amz_authority IS 'AMZ权限关联表';
COMMENT ON COLUMN amz_authority.event_id IS '事件ID（12位）';
COMMENT ON COLUMN amz_authority.ath_id IS '权限ID（01-06）';
COMMENT ON COLUMN amz_authority.crt_user_id IS '创建用户ID';
COMMENT ON COLUMN amz_authority.crt_event_id IS '创建事件ID';
COMMENT ON COLUMN amz_authority.crt_date IS '创建时间';
COMMENT ON COLUMN amz_authority.upd_user_id IS '更新用户ID';
COMMENT ON COLUMN amz_authority.upd_event_id IS '更新事件ID';
COMMENT ON COLUMN amz_authority.upd_date IS '更新时间';