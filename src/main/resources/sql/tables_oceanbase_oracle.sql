-- 数据源定义表
CREATE TABLE studio_engine_datasource
(
    datasource_id      NUMBER(19)        PRIMARY KEY,
    datasource_name    VARCHAR2(255)     NOT NULL,
    description        VARCHAR2(255),
    datasource_type    VARCHAR2(64),
    datasource_version VARCHAR2(64),
    link_json          CLOB,
    delete_id          NUMBER(19) DEFAULT 0 NOT NULL,

    create_user        NUMBER(19),
    update_user        NUMBER(19),
    create_time        DATE DEFAULT SYSDATE,
    update_time        DATE DEFAULT SYSDATE,
    CONSTRAINT uk_datasource_name_delete_id UNIQUE (datasource_name, delete_id)
);
COMMENT ON TABLE studio_engine_datasource IS '数据源定义表';
COMMENT ON COLUMN studio_engine_datasource.datasource_id IS '数据源ID';
COMMENT ON COLUMN studio_engine_datasource.datasource_name IS '数据源名称';
COMMENT ON COLUMN studio_engine_datasource.description IS '数据源描述';
COMMENT ON COLUMN studio_engine_datasource.datasource_type IS '数据源类型';
COMMENT ON COLUMN studio_engine_datasource.datasource_version IS '数据源版本';
COMMENT ON COLUMN studio_engine_datasource.link_json IS '连接信息(JSON)';
COMMENT ON COLUMN studio_engine_datasource.delete_id IS '删除标识';
COMMENT ON COLUMN studio_engine_datasource.create_user IS '创建用户';
COMMENT ON COLUMN studio_engine_datasource.update_user IS '更新用户';
COMMENT ON COLUMN studio_engine_datasource.create_time IS '创建时间';
COMMENT ON COLUMN studio_engine_datasource.update_time IS '更新时间';

-- 数据源类型定义表
CREATE TABLE studio_engine_datasource_type
(
    type_code   VARCHAR2(64) PRIMARY KEY,
    type_name   VARCHAR2(128),
    schema_json CLOB NOT NULL,
    create_time DATE DEFAULT SYSDATE
);
COMMENT ON TABLE studio_engine_datasource_type IS '数据源类型定义表';
COMMENT ON COLUMN studio_engine_datasource_type.type_code IS '类型编码';
COMMENT ON COLUMN studio_engine_datasource_type.type_name IS '类型名称';
COMMENT ON COLUMN studio_engine_datasource_type.schema_json IS 'JSON Schema';
COMMENT ON COLUMN studio_engine_datasource_type.create_time IS '创建时间';

--