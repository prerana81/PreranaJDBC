package com.pallavi.dao;

import java.sql.SQLException;

import com.pallavi.entity.Employee;

public interface Employeedao {
	public void saveEmployee(Employee e) throws SQLException;
	
	public void updateEmployee(Employee e) throws SQLException;
	public void deleteEmployee(int id) throws SQLException;
	public Employee getByEmployee(int id) throws SQLException;
	public void printAllEmployee() throws SQLException;
	
	
	
	

}
