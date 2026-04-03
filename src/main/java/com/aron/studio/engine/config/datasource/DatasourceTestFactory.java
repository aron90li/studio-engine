package com.aron.studio.engine.config.datasource;

import com.aron.studio.engine.data.datasource.DatasourceTester;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DatasourceTestFactory {

    private final List<DatasourceTester> testers;

    public DatasourceTestFactory(List<DatasourceTester> testers) {
        this.testers = testers;
    }

    public DatasourceTester getTester(String type) {
        return testers.stream()
                .filter(t -> t.supports(type))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("不支持的数据源类型: " + type));
    }
}
