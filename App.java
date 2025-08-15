package com.ems.EmployeeManagementSystem;
import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext container=new AnnotationConfigApplicationContext(JavaConfig.class);
      Main m=container.getBean(Main.class);
      m.CRUD();
      
      
     
    }
}
