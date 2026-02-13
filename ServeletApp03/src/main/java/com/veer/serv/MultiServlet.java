package com.veer.serv;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ml")
public class MultiServlet extends HttpServlet{

	private static final long serialVersionUID = 1L;

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		int v1 = Integer.parseInt(req.getParameter("v1"));
		int v2 = Integer.parseInt(req.getParameter("v2"));
		int multi = v1 * v2;
		
		res.setContentType("text/html");
		PrintWriter pw = res.getWriter();
		pw.print("Multiplacation : "+multi);
		RequestDispatcher rd = req.getRequestDispatcher("choice.html");
		rd.include(req, res);
		
		
	}
}
