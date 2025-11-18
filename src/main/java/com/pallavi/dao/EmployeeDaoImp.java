package com.pallavi.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.pallavi.entity.Employee;

public class EmployeeDaoImp implements Employeedao {

	private static Connection connection;

	static {
		try {
			connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/prerana", "root", "root");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}  

	@Override
	public void saveEmployee(Employee e) throws SQLException {
		// TODO Auto-generated method stub
		Statement statement = connection.createStatement();
		statement.executeUpdate("insert into employee values (" + e.getId() + ",'" + e.getName() + "','" + e.getGender()
				+ "'," + e.getSalary() + ")");
		System.out.println("Tx done.................");

	}

	@Override
	public void updateEmployee(Employee e) throws SQLException {
		// TODO Auto-generated method stub
		Statement statement = connection.createStatement();
		statement.executeUpdate(
				"update employee set name = 'nitiya', gender='" + e.getGender() + "' where id = " + e.getId());
		System.out.println("update done.................");

	}

	@Override
	public void deleteEmployee(int id) throws SQLException {
		// TODO Auto-generated method stub
		Statement statement = connection.createStatement();
		statement.executeUpdate(" delete from employee where id = " + id);
		System.out.println("delete done.................");
	}

	@Override
	public Employee getByEmployee(int id) throws SQLException {
		// TODO Auto-generated method stub

		Statement statement = connection.createStatement();
		ResultSet rs = statement.executeQuery("select  * from employee  where id = " + id);
		rs.next();

		Employee emp = new Employee(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getInt(4));

		while (rs.next()) {
			System.out.println("EmpId = " + rs.getInt(1) + "\t Name = " + rs.getString(2) + "\t Gender = "
					+ rs.getString(3) + "\t salary =" + rs.getInt(4));
		}

		System.out.println("select * from employee");
		return null;
	}

	@Override
	public void printAllEmployee() throws SQLException {
		// TODO Auto-generated method stub
		Statement statement = connection.createStatement();
		ResultSet rs = statement.executeQuery("select  * from employee");
		while (rs.next()) {
			System.out.println("EmpId = " + rs.getInt(1) + "\t Name = " + rs.getString(2) + "\t Gender = "
					+ rs.getString(3) + "\t salary =" + rs.getInt(4));
		}

		System.out.println("select * from employee");

	}

}
