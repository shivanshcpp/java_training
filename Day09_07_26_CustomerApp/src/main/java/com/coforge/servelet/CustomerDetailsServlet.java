package com.coforge.servelet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import com.coforge.model.Customer;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class CustomerDetailsServlet
 */
@WebServlet("/CustomerDetailsServlet")
public class CustomerDetailsServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	static Connection con = null;

	@Override
	public void init() throws ServletException {
		super.init();
		ServletContext context = getServletContext();
		try {
			Class.forName(context.getInitParameter("driver"));
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			con = DriverManager.getConnection(context.getInitParameter("url"), context.getInitParameter("uname"),
					context.getInitParameter("pwd"));
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		ArrayList<Customer> customers = new ArrayList<>();
//
//		        customers.add(new Customer(101, "Shivansh", "Mumbai"));
//		        customers.add(new Customer(102, "Rahul", "Delhi"));
//		        customers.add(new Customer(103, "Priya", "Pune"));
//		        customers.add(new Customer(104, "Amit", "Bangalore"));
//		        customers.add(new Customer(105, "Neha", "Chennai"));
//		        customers.add(new Customer(106, "Rohit", "Hyderabad"));
//		        customers.add(new Customer(107, "Anjali", "Kolkata"));
//		        customers.add(new Customer(108, "Vikas", "Jaipur"));
//		        customers.add(new Customer(109, "Pooja", "Lucknow"));
//		        customers.add(new Customer(110, "Karan", "Ahmedabad"));
		String query = "select * from Customer";
		Statement st = null;
		ResultSet rs = null;
		try {
			st = con.createStatement();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			rs = st.executeQuery(query);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		try {
			while (rs.next()) {
				Customer c = new Customer();
				c.setCid(rs.getInt(1));
				c.setCname(rs.getString(2));
				c.setCity(rs.getString(3));
				customers.add(c);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		request.setAttribute("customerList", customers);
		RequestDispatcher rd = request.getRequestDispatcher("details.jsp");
		rd.forward(request, response);

	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
