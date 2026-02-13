package com.parichakra.nepalienglishdateconverter;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import javax.sql.DataSource;

@SpringBootApplication
public class NepaliEnglishDateConverterApplication {

    public static void main(String[] args) {
        SpringApplication.run(NepaliEnglishDateConverterApplication.class, args);
    }

    // ---------------- Test SQLite Connection ----------------
    @Bean
    public CommandLineRunner testConnection(DataSource dataSource) {
        return args -> {
            try (var conn = dataSource.getConnection()) {
                System.out.println("SQLite connected: " + conn.getMetaData().getURL());
            } catch (Exception e) {
                e.printStackTrace();
            }
        };
    }

}
