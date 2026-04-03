package com.aron.studio.engine.data.datasource.req;

import lombok.Data;

@Data
public class UpdateDatasourceReq {

    private String datasourceId;
    private String datasourceName;
    private String description;

    private String datasourceType;
    private String datasourceVersion;
    private String linkJson;
}
