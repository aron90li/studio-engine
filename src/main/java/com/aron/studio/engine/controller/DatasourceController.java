package com.aron.studio.engine.controller;

import com.aron.studio.engine.data.Response;
import com.aron.studio.engine.data.UserContext;
import com.aron.studio.engine.data.datasource.req.FeignTestReq;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/datasource")
public class DatasourceController {

    @PostMapping("/postFeignTest")
    public Response<Map<String, String>> postFeignTest(@RequestBody FeignTestReq req) {

        Map<String, String> result = Map.of("userId", UserContext.getUserId(), "role", UserContext.getRole(), "req", req.getReq());
        return Response.success(result);
    }

    @GetMapping("/getFeignTest")
    public Response<Map<String, String>> getFeignTest(@RequestParam("req") String req) {
        log.info("call method getFeignTest, param: {}", req);
        Map<String, String> result = Map.of("userId", UserContext.getUserId(), "role", UserContext.getRole(), "req", req);
        return Response.success(result);
    }


}
