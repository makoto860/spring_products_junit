package com.example.config;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
public class DBConnection {
	// MySQLとの接続設定
	@Bean
	public DataSource dataSource() {
	    DriverManagerDataSource dataSource =
	        new DriverManagerDataSource();

	    dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
        dataSource.setUrl("jdbc:mysql://localhost:3306/products_junit_db?useSSL=false&serverTimezone=Asia/Tokyo");
        dataSource.setUsername("root");
        dataSource.setPassword("kI7&l^l!AK6p");

        return dataSource;
    }
	
	// SQL実行用のJdbcTemplate
    @Bean
    public JdbcTemplate jdbcTemplate(DataSource dataSource) {
        return new JdbcTemplate(dataSource);
    }
}
