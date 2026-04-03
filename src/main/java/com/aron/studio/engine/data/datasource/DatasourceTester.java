package com.aron.studio.engine.data.datasource;

public interface DatasourceTester {
    /**
     * 是否支持该类型
     */
    boolean supports(String datasourceType);

    /**
     * 测试连接
     */
    void testConnection(String linkJson);
}
