package com.pallavi;

import java.sql.Connection;
import com.pallavi.dao.Employeedao;
import com.pallavi.dao.EmployeeDaoImp;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import com.pallavi.entity.Employee;

public class Main {

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub

		Employee e1 = new Employee( 4,"vashnavi","f", 200000);

		Employeedao edao = new EmployeeDaoImp();
		edao.saveEmployee(e1);
		edao.deleteEmployee(7);
		edao.updateEmployee(e1);
		edao.printAllEmployee();

		/*
		 * Connection connection =
		 * DriverManager.getConnection("jdbc:mysql://localhost:3306/xyz_company",
		 * "root", "root"); Statement statement = connection.createStatement();
		 * statement.executeUpdate("insert into employee values(8,'Rohit',4000)");
		 */
		System.out.println("Main.main()");
	}

}
