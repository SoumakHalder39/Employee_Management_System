package com.ems.EmployeeManagementSystem;
import java.util.Scanner;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
@Configuration
public class JavaConfig {

	@Bean
	public DriverManagerDataSource dmds() {
		DriverManagerDataSource con=new DriverManagerDataSource();
		con.setDriverClassName(" com.mysql.cj.jdbc.Driver");
		con.setUrl("jdbc:mysql://localhost:3306/ems");
		con.setUsername("root");
		con.setPassword("Riku@123");
		return con;
		
	}

    @Bean
    public JdbcTemplate jdbc() {
    	JdbcTemplate jdbc=new JdbcTemplate();
    	jdbc.setDataSource(dmds());
    	return jdbc;
	}
    @Bean 
    public Scanner sc() {
    	Scanner scanner=new Scanner(System.in);
    	return scanner;
    }
    @Bean 
    public EmployeeCRUD emp() {
    	EmployeeCRUD emp=new EmployeeCRUD();
    	return emp;
    }
    @Bean
    public Main m() {
    	Main m1=new Main();
    	return m1;
    }
    
    
	
	
	
}
