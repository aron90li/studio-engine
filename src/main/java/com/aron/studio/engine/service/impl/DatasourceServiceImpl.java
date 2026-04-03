package com.aron.studio.engine.service.impl;

import com.aron.studio.engine.config.datasource.DatasourceTestFactory;
import com.aron.studio.engine.data.datasource.DatasourceTester;
import com.aron.studio.engine.data.datasource.req.CreateDatasourceReq;
import com.aron.studio.engine.data.datasource.req.DeleteDatasourceReq;
import com.aron.studio.engine.data.datasource.req.TestConnectionReq;
import com.aron.studio.engine.data.datasource.req.UpdateDatasourceReq;
import com.aron.studio.engine.data.datasource.vo.DatasourceTypeVO;
import com.aron.studio.engine.data.datasource.vo.DatasourceVO;
import com.aron.studio.engine.mapper.DatasourceMapper;
import com.aron.studio.engine.service.DatasourceService;
import com.aron.studio.engine.util.SnowflakeIdGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DatasourceServiceImpl implements DatasourceService {

    @Autowired
    private DatasourceMapper datasourceMapper;

    @Autowired
    private SnowflakeIdGenerator snowflakeIdGenerator;

    @Autowired
    private DatasourceTestFactory datasourceTestFactory;

    @Override
    public List<DatasourceTypeVO> selectDatasourceType(String typeCode) {
        return datasourceMapper.selectDatasourceType(typeCode);
    }

    @Override
    public String createDatasource(CreateDatasourceReq req, String userId) {
        Long datasourceId = snowflakeIdGenerator.nextId();
        datasourceMapper.createDatasource(datasourceId, req, parseOptionalLong(userId, "userId"));
        return String.valueOf(datasourceId);
    }

    @Override
    public int updateDatasource(UpdateDatasourceReq req, String userId) {
        return datasourceMapper.updateDatasource(parseRequiredLong(req.getDatasourceId(), "datasourceId"),
                req,
                parseOptionalLong(userId, "userId"),
                LocalDateTime.now());
    }

    @Override
    public int deleteDatasource(DeleteDatasourceReq req, String userId) {
        return datasourceMapper.deleteDatasource(parseRequiredLong(req.getDatasourceId(), "datasourceId"),
                parseOptionalLong(userId, "userId"),
                LocalDateTime.now());
    }

    @Override
    public List<DatasourceVO> selectDatasource() {
        return datasourceMapper.selectDatasource();
    }

    @Override
    public String testConnection(TestConnectionReq req) {
        DatasourceTester tester = datasourceTestFactory.getTester(req.getDatasourceType());
        tester.testConnection(req.getLinkJson());
        return "success";
    }

    private Long parseOptionalLong(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            return null;
        }
        try {
            return Long.valueOf(value);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(fieldName + " is not a valid number");
        }
    }

    private Long parseRequiredLong(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " is required");
        }
        return parseOptionalLong(value, fieldName);
    }

}
