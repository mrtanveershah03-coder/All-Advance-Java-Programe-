package com.mrs.retrive;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/first")
public class RetriveServlet extends HttpServlet{
	private static final long serialVersionUID = 1L;
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int id = Integer.parseInt(req.getParameter("id"));
		
		PrintWriter pw = resp.getWriter();
		resp.setContentType("text/html");
		
		RetriveDAO rdao = new RetriveDAO();
		
		MODEL mo = rdao.getBookInfor(id);
		
		if(mo==null) {
			pw.println("Wrong Book id.......");
			RequestDispatcher rd = req.getRequestDispatcher("Input.html");
			rd.include(req, resp);
		}
		else {
			pw.println("<a href='second?code="+mo.getbCode()+"&BName="+mo.getbName()+"&Bprice="+mo.getbPrice()+"&bAuthor="+mo.getbAuthor()+"'>View Book Details</a>");
		}
		
	}

}
