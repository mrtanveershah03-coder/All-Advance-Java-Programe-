package com.mrs.retrive;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/second")
public class SecondServlet extends HttpServlet{

	private static final long serialVersionUID = 1L;
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		PrintWriter pw = resp.getWriter();
		resp.setContentType("text/html");
		pw.print("=============Details==============");
		pw.print("<br> Book code : " +req.getParameter("code"));
		pw.print("<br> Book Name : " + req.getParameter("BName"));
		pw.print("<br> Book Price : " + req.getParameter("Bprice"));
		pw.print("<br Book Author : >" + req.getParameter("bAuthor"));	
		
	}
	

}
