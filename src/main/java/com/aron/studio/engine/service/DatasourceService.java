package com.aron.studio.engine.service;

import com.aron.studio.engine.data.datasource.req.CreateDatasourceReq;
import com.aron.studio.engine.data.datasource.req.DeleteDatasourceReq;
import com.aron.studio.engine.data.datasource.req.TestConnectionReq;
import com.aron.studio.engine.data.datasource.req.UpdateDatasourceReq;
import com.aron.studio.engine.data.datasource.vo.DatasourceTypeVO;
import com.aron.studio.engine.data.datasource.vo.DatasourceVO;

import java.util.List;

public interface DatasourceService {

    List<DatasourceTypeVO> selectDatasourceType(String typeCode);

    String createDatasource(CreateDatasourceReq req, String userId);

    int updateDatasource(UpdateDatasourceReq req, String userId);

    int deleteDatasource(DeleteDatasourceReq req, String userId);

    List<DatasourceVO> selectDatasource();

    String testConnection(TestConnectionReq req);
}
