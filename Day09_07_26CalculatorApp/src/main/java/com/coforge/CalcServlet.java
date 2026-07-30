package com.coforge;

import java.io.IOException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class CalcServlet
 */
@WebServlet("/CalcServlet")
public class CalcServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
    public CalcServlet() {
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
//		PrintWriter out=response.getWriter();
//		out.println("Simple Calculator");
		String firstNum=request.getParameter("first");
		String secondNum=request.getParameter("second");
		String operation=request.getParameter("op");
		RequestDispatcher rd=request.getRequestDispatcher("index.jsp");
		Integer ans=0;
		if("+".equals(operation)) {
			ans=Integer.parseInt(firstNum)+Integer.parseInt(secondNum);
			request.setAttribute("answer", ans);
			rd = request.getRequestDispatcher("output.jsp");
			rd.forward(request, response);
		}
		else if("-".equals(operation)) {
			ans=Integer.parseInt(firstNum)-Integer.parseInt(secondNum);
			request.setAttribute("answer", ans);
			rd=request.getRequestDispatcher("output.jsp");
			rd.forward(request, response);
		}
		else if("*".equals(operation)) {
			ans=Integer.parseInt(firstNum)*Integer.parseInt(secondNum);
			request.setAttribute("answer", ans);
			rd=request.getRequestDispatcher("output.jsp");
			rd.forward(request, response);
		}
		else if("/".equals(operation)) {
			ans=Integer.parseInt(firstNum)/Integer.parseInt(secondNum);
			request.setAttribute("answer", ans);
			rd=request.getRequestDispatcher("output.jsp");
			rd.forward(request, response);
		}
		else {
			rd=request.getRequestDispatcher("error.jsp");
			rd.forward(request, response);
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
