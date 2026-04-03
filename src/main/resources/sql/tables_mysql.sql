-- 数据源定义表
CREATE TABLE if not exists studio_engine_datasource (
    id                  BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '自增主键,技术主键,不参与业务',
    datasource_id       BIGINT          UNIQUE NOT NULL   COMMENT '数据源id',
    datasource_name     VARCHAR(255)    NOT NULL          COMMENT '数据源名称, 未删除时唯一',
    description         VARCHAR(255)                      COMMENT '数据源描述',
    datasource_type     VARCHAR(255)                      COMMENT '数据源类型, Kafka, MySQL, OceanBase, Oracle, Hive, Paimon, ES等',
    datasource_version  VARCHAR(255)                      COMMENT '数据源版本',
    link_json           TEXT                              COMMENT '连接信息',
    delete_id           BIGINT          NOT NULL DEFAULT 0 COMMENT '0-未删除, >0-已删除,存储 datasource_id',
    create_user         BIGINT                            COMMENT '创建用户',
    update_user         BIGINT                            COMMENT '修改用户',
    create_time         DATETIME        DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time         DATETIME        DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
    UNIQUE (datasource_name, delete_id)
) COMMENT '数据源定义表';

-- 数据源类型定义表
CREATE TABLE studio_engine_datasource_type (
     id              BIGINT PRIMARY KEY AUTO_INCREMENT,
     type_code       VARCHAR(64) UNIQUE NOT NULL,
     type_name       VARCHAR(128),
     schema_json     TEXT NOT NULL      COMMENT '表单Schema(JSON Schema)',
     create_time     DATETIME DEFAULT CURRENT_TIMESTAMP
) COMMENT '数据源类型定义表';

