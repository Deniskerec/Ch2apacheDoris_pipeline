package com.example.postgrestodorisetlapplication.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

@Component
public class ConnectionTester {

    private static final Logger log = LoggerFactory.getLogger(ConnectionTester.class);

    private final DataSource postgresDataSource;
    private final DataSource dorisDataSource;

    // Use @Qualifier to specify which bean to inject, matching the names in the Config classes
    public ConnectionTester(
            @Qualifier("postgresDataSource") DataSource postgresDataSource,
            @Qualifier("dorisDataSource") DataSource dorisDataSource) {
        this.postgresDataSource = postgresDataSource;
        this.dorisDataSource = dorisDataSource;
    }

    /**
     * Executes a test query against a given data source.
     * @param dataSource The DataSource object (Postgres or Doris).
     * @param dbName The name of the database (for logging).
     */
    public void testConnection(DataSource dataSource, String dbName) {
        log.info("--- Testing connection to {} ---", dbName);
        try (Connection conn = dataSource.getConnection();
             Statement stmt = conn.createStatement()) {

            // Execute a simple, non-destructive query to confirm connection and driver function
            ResultSet rs = stmt.executeQuery("SELECT 1");

            if (rs.next() && rs.getInt(1) == 1) {
                log.info("SUCCESS: Connection to {} established and test query passed.", dbName);
            } else {
                log.error("FAILURE: Connection to {} established, but test query failed or returned unexpected result.", dbName);
            }

        } catch (Exception e) {
            log.error("CRITICAL FAILURE: Could not connect to {} using URL {}. Check network, credentials, and firewall.",
                    dbName,
                    // Attempt to log the URL, handling potential errors
                    safeGetUrl(dataSource),
                    e);
        }
    }

    private String safeGetUrl(DataSource dataSource) {
        try (Connection conn = dataSource.getConnection()) {
            return conn.getMetaData().getURL();
        } catch (Exception e) {
            return "https://www.vocabulary.com/dictionary/unretrievable";
        }
    }

    public void runAllTests() {
        testConnection(postgresDataSource, "PostgreSQL (SOURCE)");
        testConnection(dorisDataSource, "Apache Doris (DESTINATION)");
    }
}