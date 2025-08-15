package com.ems.EmployeeManagementSystem;

import java.util.List;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;

public class EmployeeCRUD {
	@Autowired
	private Scanner sc;
	@Autowired
	private JdbcTemplate template;
	public void addEmp() {
		sc.nextLine();
		System.out.println("Enter the Employee ID:");
		String id=sc.nextLine();
		System.out.println("Enter the Employee NAME:");
		String name=sc.nextLine();
		System.out.println("Enter the Employee's DEPARTMENT:");
		String dept=sc.nextLine();
		System.out.println("Enter the Employee's SALARY:");
		int salary=sc.nextInt();
		String query="insert into emp values (?,?,?,?)";
		template.update(query,id,name,dept,salary);
		System.out.println("Employee has been added successfully");
		
	}
	public void deleteEmpbyId() {
		sc.nextLine();
		System.out.println("Enter the id of the employee you want to delete:");
		String id=sc.nextLine();
		String query="delete from emp where id=?";
		template.update(query,id);
		System.out.println("Employee has been deleted successfully");
	}
	public void watchallEmp() {
		EmployeeMapper e1=new EmployeeMapper();
		String query="select * from emp ";
		List<Employee> emp=template.query(query, e1);
		for(Employee e:emp) {
			System.out.println("[Employee: "+e.getId()+" "+e.getName()+" "+e.getDept()+" "+e.getSalary()+"]");
		}
	}
	public void editEmp() {
		sc.nextLine();
		System.out.println("Enter the id of the employee you want to edit:");
		String id=sc.nextLine();
		System.out.println("What you want to edit:");
		System.out.println("1:Name");
		System.out.println("2:Department");
		System.out.println("3:Salary");
		int choice=sc.nextInt();
		sc.nextLine();
        if(choice==1) {
		    System.out.println("Enter the new Name of the Employee:");
			String name=sc.nextLine();
			String query="update emp set name=? where id=? ";
			template.update(query,name,id);
			System.out.println("Employee's name has been updated successfully");
		}
        else if(choice== 2) {
			System.out.println("Enter the new Department of the Employee:");
			String dept=sc.nextLine();
			String query1="update emp set dept=? where id=? ";
			template.update(query1,dept,id);
			System.out.println("Employee's Department has been updated successfully");
        }
        else if(choice== 3) {
			System.out.println("Enter the new Salary of the Employee:");
			int salary=sc.nextInt();
			sc.nextLine();
			String query2="update emp set salary=? where id=? ";
			template.update(query2,salary,id);
			System.out.println("Employee's Salary has been updated successfully");
        }
        else{
        	System.out.println("wrong input");
		}
		
	}
	
}
