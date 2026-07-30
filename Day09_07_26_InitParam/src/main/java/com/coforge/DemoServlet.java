package com.coforge;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
/**
 * Servlet implementation class DemoServlet
 */
//@WebServlet("/DemoServlet")
public class DemoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	String url;
	String userName;
	String pwd;
    /**
     * Default constructor. 
     */
    public DemoServlet() {
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    @Override
    public void init() throws ServletException {
    	super.init();
    	url=getInitParameter("url");
    	userName=getInitParameter("userName");
    	pwd=getInitParameter("password");
    }
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException
	, IOException {
		// TODO Auto-generated method stub
		PrintWriter out=response.getWriter();
		out.println("Hello World!");
		out.println("MySQL db Configuration");
		out.println("mysql url"+url);
		out.println("mysql username"+userName);
		out.println("mysql password"+pwd);
		out.close();
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
