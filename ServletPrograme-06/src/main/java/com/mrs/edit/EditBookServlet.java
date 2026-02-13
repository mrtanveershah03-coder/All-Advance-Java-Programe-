package com.mrs.edit;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/edit")
public class EditBookServlet extends HttpServlet{
	
	private static final long serialVersionUID = 1L;
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		ModelBookBean mbb = new ModelBookBean();
		mbb.setV1(Integer.parseInt(req.getParameter("v1")));
		mbb.setV2(Integer.parseInt(req.getParameter("v2")));
		
		BookUpdateDAO bud = new BookUpdateDAO();
		int k = bud.UpdateData(mbb);
		
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
		
		if(k>0) {
			pw.print("<h2>Data Update succesfully...</h2>");
			RequestDispatcher rd = req.getRequestDispatcher("EditBookDetails.html");
			rd.include(req, res);
			
		}
		else {
			pw.print("<h2>Data Update Fail...</h2>");
			RequestDispatcher rd = req.getRequestDispatcher("EditBookDetails.html");
			rd.include(req, res);
			
		}
		
		
	}
}
