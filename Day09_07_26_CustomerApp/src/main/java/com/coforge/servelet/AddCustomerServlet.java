package com.coforge.servelet;

import java.sql.Statement;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.coforge.model.Customer;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class AddCustomerServlet
 */
@WebServlet("/AddCustomerServlet")
public class AddCustomerServlet extends HttpServlet {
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
		List<Customer> customers = new ArrayList<Customer>();
		PreparedStatement ps = null;
		Statement st = null;
		ResultSet rs = null;
		String query = "Insert into customer values(?,?,?)";
		try {
			ps = con.prepareStatement(query);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			ps.setInt(1, (Integer.parseInt(request.getParameter("cid"))));
			ps.setString(2, request.getParameter("cname"));
			ps.setString(3, request.getParameter("city"));
			ps.executeUpdate();
		} catch (NumberFormatException | SQLException e) {
			e.printStackTrace();
		}
		query = "select * from Customer";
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
//		Customer addCustomer=new Customer(,,);
//        customers.add(addCustomer);
//        request.setAttribute("customerList", customers);
//        RequestDispatcher rd=request.getRequestDispatcher("details.jsp");
//        rd.forward(request, response);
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
