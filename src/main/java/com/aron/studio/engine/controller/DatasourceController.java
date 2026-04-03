package com.aron.studio.engine.controller;

import com.aron.studio.engine.data.Response;
import com.aron.studio.engine.data.UserContext;
import com.aron.studio.engine.data.datasource.req.CreateDatasourceReq;
import com.aron.studio.engine.data.datasource.req.DeleteDatasourceReq;
import com.aron.studio.engine.data.datasource.req.TestConnectionReq;
import com.aron.studio.engine.data.datasource.req.UpdateDatasourceReq;
import com.aron.studio.engine.data.datasource.vo.DatasourceTypeVO;
import com.aron.studio.engine.data.datasource.vo.DatasourceVO;
import com.aron.studio.engine.service.DatasourceService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/datasource")
public class DatasourceController {

    @Autowired
    private DatasourceService datasourceService;

    @GetMapping("/selectDatasourceType")
    public Response<List<DatasourceTypeVO>> selectDatasourceType(
            @RequestParam(name = "typeCode", required = false) String typeCode) {
        log.info("userId: {}, role: {}", UserContext.getUserId(), UserContext.getRole());
        return Response.success(datasourceService.selectDatasourceType(typeCode));
    }

    @PostMapping("/createDatasource")
    public Response<String> createDatasource(@RequestBody CreateDatasourceReq req) {
        return Response.success(datasourceService.createDatasource(req, UserContext.getUserId()));
    }

    @PostMapping("/updateDatasource")
    public Response<Integer> updateDatasource(@RequestBody UpdateDatasourceReq req) {
        return Response.success(datasourceService.updateDatasource(req, UserContext.getUserId()));
    }

    @PostMapping("/deleteDatasource")
    public Response<Integer> deleteDatasource(@RequestBody DeleteDatasourceReq req) {
        return Response.success(datasourceService.deleteDatasource(req, UserContext.getUserId()));
    }

    @GetMapping("/selectDatasource")
    public Response<List<DatasourceVO>> selectDatasource() {
        return Response.success(datasourceService.selectDatasource());
    }

    @PostMapping("/testConnection")
    public Response<String> testConnection(@RequestBody TestConnectionReq req) {
        log.info("call testConnection, param: {}", req);
        return Response.success(datasourceService.testConnection(req));
    }

}
