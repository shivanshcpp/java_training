package com.coforge.Day08_07_26PRJ;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;

public class InsertApp {

	public static void main(String[] args) throws SQLException, ClassNotFoundException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Driver Loaded");
		String url = "jdbc:mysql://localhost:3306/employee";
		String uname = "root";
		String password = "root";
		Connection con = DriverManager.getConnection(url, uname, password);
		System.out.println("Connection Established");
		String query="insert into employeesalary values (?,?,?,?,?)";
		PreparedStatement ps=con.prepareStatement(query);
		ps.setInt(1, 999);
		ps.setString(2, "Shivi");
		ps.setString(3, "Finance");
		ps.setDouble(4, 45000.0);
		ps.setDate(5, java.sql.Date.valueOf(LocalDate.now()));
		ps.executeUpdate();
	}

}
