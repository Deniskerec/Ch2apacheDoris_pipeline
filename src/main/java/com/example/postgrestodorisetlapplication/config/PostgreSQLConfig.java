package com.example.postgrestodorisetlapplication.config;

import com.zaxxer.hikari.HikariDataSource;
import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * POSTGRESQL CONFIGURATION
 *
 * To je kot tvoj DataSourceConfig.java v Pulsar projektu!
 *
 * Ta class naredi:
 * 1. DataSource - connection pool za PostgreSQL
 * 2. JdbcTemplate - tool za SQL queries
 */
@Configuration  // ← Pove Spring-u: "Ta class ima configuration!"
public class PostgreSQLConfig {

    // PREBERI VREDNOSTI IZ application.properties
    @Value("${spring.datasource.postgresql.jdbc-url}")
    private String jdbcUrl;

    @Value("${spring.datasource.postgresql.username}")
    private String username;

    @Value("${spring.datasource.postgresql.password}")
    private String password;

    @Value("${spring.datasource.postgresql.driver-class-name}")
    private String driverClassName;

    /**
     * POSTGRESQL DATASOURCE
     *
     * DataSource = Connection pool (bazen povezav)
     * Namesto da vsakič ustvariš novo povezavo, uporabljaš iz pool-a!
     *
     * @Primary - Če obstaja več DataSource-ov, ta je glavni
     */
    @Bean(name = "postgresqlDataSource")
    @Primary
    public DataSource postgresqlDataSource() {
        // HikariCP - najboljši connection pool za Java (vgrajen v Spring Boot)
        HikariDataSource dataSource = new HikariDataSource();

        dataSource.setJdbcUrl(jdbcUrl);
        dataSource.setUsername(username);
        dataSource.setPassword(password);
        dataSource.setDriverClassName(driverClassName);

        // CONNECTION POOL SETTINGS
        dataSource.setMaximumPoolSize(10);  // Max 10 povezav
        dataSource.setMinimumIdle(5);       // Vedno vsaj 5 povezav ready
        dataSource.setConnectionTimeout(30000);  // 30 sekund timeout
        dataSource.setIdleTimeout(600000);  // 10 minut idle timeout

        System.out.println("✅ PostgreSQL DataSource configured!");
        System.out.println("   URL: " + jdbcUrl);
        System.out.println("   Pool size: 10");

        return dataSource;
    }

    /**
     * POSTGRESQL JDBC TEMPLATE
     *
     * JdbcTemplate = Tool za izvajanje SQL queries
     * Kot Python-ov cursor, ampak za Java!
     *
     * Spring bo AUTOMATICALLY INJECTED ta JdbcTemplate v druge classe!
     */
    @Bean(name = "postgresqlJdbcTemplate")
    public JdbcTemplate postgresqlJdbcTemplate(DataSource postgresqlDataSource) {
        System.out.println("✅ PostgreSQL JdbcTemplate created!");
        return new JdbcTemplate(postgresqlDataSource);
    }
}