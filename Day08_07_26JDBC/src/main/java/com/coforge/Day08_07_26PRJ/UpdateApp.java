package com.coforge.Day08_07_26PRJ;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UpdateApp {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Driver Loaded");
		String url = "jdbc:mysql://localhost:3306/employee";
		String uname = "root";
		String password = "root";
		Connection con = DriverManager.getConnection(url, uname, password);
		System.out.println("Connection Established");
		String query="Update employeesalary set salary =? where emp_name=?";
		PreparedStatement ps=con.prepareStatement(query);
		ps.setDouble(1, 70000);
		ps.setString(2, "Shivi");
		int noOfRows=ps.executeUpdate();
		System.out.println(noOfRows+ " Got Updated");
		
	}

}
