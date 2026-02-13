package com.veer.serv;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/choice")
public class ChoiceServlet extends HttpServlet{

	private static final long serialVersionUID = 1L;

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		String s1 = req.getParameter("s1");
		
		if(s1.equalsIgnoreCase("add")) {
			RequestDispatcher rd = req.getRequestDispatcher("ad");
			rd.forward(req, res);
		}
		else if(s1.equalsIgnoreCase("mul")) {
			RequestDispatcher rd = req.getRequestDispatcher("ml");
			rd.forward(req, res);
		}
		else {
			RequestDispatcher rd = req.getRequestDispatcher("sb");
			rd.forward(req, res);
		}
	}
}
