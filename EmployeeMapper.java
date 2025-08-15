package com.ems.EmployeeManagementSystem;


import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.tree.TreePath;

import org.springframework.jdbc.core.RowMapper;

public class EmployeeMapper implements RowMapper<Employee> {

	@Override
	public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {
	    Employee e1=new Employee();
	    e1.setId(rs.getString("id"));
	    e1.setName(rs.getString("name"));
	    e1.setDept(rs.getString("dept"));
	    e1.setSalary(rs.getInt("salary"));
		return e1;
	}

	
	
	
}
