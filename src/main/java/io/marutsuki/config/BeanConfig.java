package io.marutsuki.config;

import jakarta.enterprise.inject.Default;
import jakarta.inject.Singleton;
import jakarta.ws.rs.Produces;
import tools.jackson.dataformat.csv.CsvMapper;

@Singleton
public final class BeanConfig {

    @Default
    @Produces
    public CsvMapper csvMapper() {
        return new CsvMapper();
    }
}
