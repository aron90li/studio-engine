package com.aron.studio.engine.config;

import com.aron.studio.engine.data.Response;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public Response<?> handleRuntimeException(RuntimeException e, HttpServletRequest request) {
        log.error("Runtime 异常 | uri={} | method={} | msg={}", request.getRequestURI(), request.getMethod(), e.getMessage(), e);
        return Response.fail(e.getMessage());
    }

    // 兜底异常处理 ------------------------------------------------------------------------------------------------------
    @ExceptionHandler(Exception.class)
    public Response<?> handleException(Exception e, HttpServletRequest request) {
        log.error("系统异常 | uri={} | method={} | msg={}", request.getRequestURI(), request.getMethod(), e.getMessage(), e);
        return Response.fail("系统异常：" + e.getMessage());
    }


}
