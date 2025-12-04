package com.example.postgrestodorisetlapplication;

import com.example.postgrestodorisetlapplication.service.ConnectionTester; // <-- MISSING IMPORT
import org.springframework.beans.factory.annotation.Autowired; // <-- MISSING IMPORT
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.jdbc.DataSourceTransactionManagerAutoConfiguration;
import org.springframework.context.annotation.ComponentScan;

// Exclude DataSource AutoConfiguration to prevent Spring from trying to configure a single default DataSource
@SpringBootApplication(exclude = {
        DataSourceAutoConfiguration.class,
        DataSourceTransactionManagerAutoConfiguration.class
})
// Ensure Spring scans the correct packages for configuration and components
@ComponentScan(basePackages = "com.example.postgrestodorisetlapplication")
public class PostgresToDorisEtlApplication implements CommandLineRunner {

    // Inject the ConnectionTester bean created by Spring
    // @Autowired is used to request the bean instance from the Spring context
    @Autowired
    private ConnectionTester connectionTester;

    public static void main(String[] args) {
        SpringApplication.run(PostgresToDorisEtlApplication.class, args);
    }

    /**
     * This method runs once the Spring application context is loaded.
     */
    @Override
    public void run(String... args) throws Exception {
        System.out.println("Starting ETL Application Connection Tests...");

        // Run the connection tests upon startup
        connectionTester.runAllTests();

        System.out.println("Connection Tests Complete. Application running...");
        // You might stop the application here if this is just a quick test
        // System.exit(0);
    }
}