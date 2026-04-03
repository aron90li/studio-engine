package com.aron.studio.engine.data.enums;

public enum DatasouceEnum {
    // 通用成功失败
    KAFKA("Kafka", "Kafka"),
    MYSQL("MySQL", "MySQL");

    private String code;
    private String desc;

    DatasouceEnum(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMsg() {
        return desc;
    }

    public void setMsg(String msg) {
        this.desc = msg;
    }

}
