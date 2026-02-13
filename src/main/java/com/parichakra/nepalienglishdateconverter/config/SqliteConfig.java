package com.parichakra.nepalienglishdateconverter.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.sqlite.SQLiteDataSource;

import javax.sql.DataSource;

@Configuration
public class SqliteConfig {
    @Value("${sqlite.db-path}")
    private String dbPath;  // Reads path from application.yml

    @Bean
    public DataSource dataSource() {
        SQLiteDataSource dataSource = new SQLiteDataSource();
        dataSource.setUrl("jdbc:sqlite:" + dbPath);  // Set JDBC URL to absolute path
        return dataSource;
    }

}
