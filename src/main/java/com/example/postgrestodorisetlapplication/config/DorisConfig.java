package com.example.postgrestodorisetlapplication.config;

import javax.sql.DataSource;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DorisConfig {

    // Spring will automatically map properties starting with 'spring.datasource.doris'
    // to this DataSource bean.
    @Bean(name = "dorisDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.doris")
    public DataSource dorisDataSource() {
        // Apache Doris uses the MySQL driver/protocol for JDBC connection.
        return DataSourceBuilder.create().build();
    }
}