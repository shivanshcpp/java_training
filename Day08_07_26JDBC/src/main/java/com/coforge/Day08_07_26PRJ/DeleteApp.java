package com.coforge.Day08_07_26PRJ;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DeleteApp {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Driver Loaded");
		String url = "jdbc:mysql://localhost:3306/employee";
		String uname = "root";
		String password = "root";
		Connection con = DriverManager.getConnection(url, uname, password);
		System.out.println("Connection Established");
		String query="Delete from employeesalary where emp_name=?";
		PreparedStatement ps=con.prepareStatement(query);
		ps.setString(1, "Shivi");
		int noOfRows=ps.executeUpdate();
		System.out.println(noOfRows+ " Got Updated");

	}

}
