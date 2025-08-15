package com.ems.EmployeeManagementSystem;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;

public class Main {
	@Autowired
	private Scanner sc;
	@Autowired
	private EmployeeCRUD emp;
	
	void CRUD() {
		 boolean flag=true;
	     while(flag) {
		   	  System.out.println("Welcome Admin!!");
		   	  System.out.println("1:Add an new Employee");
		   	  System.out.println("2:Edit an existing Employee");
		   	  System.out.println("3:Delete an Employee by ID");
		   	  System.out.println("4:Check all Employee");
		   	  System.out.println("5:Logout");
		   	  int choice=sc.nextInt();
		   	 switch(choice) {
		   	 case 1:emp.addEmp();
		   		   break;
		   	 case 2:emp.editEmp();
		  		   break;
		   	 case 3:emp.deleteEmpbyId();
		   	       break;
		   	 case 4:emp.watchallEmp();
		  		   break;
		   	 case 5:System.out.println("Thank you admin!! and You are logged out now");
		   	     flag=false;
		   	       break;
		   	 } 				
        } 
	}
}
