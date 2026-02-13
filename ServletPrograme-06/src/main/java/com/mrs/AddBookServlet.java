package com.mrs;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/add")
public class AddBookServlet extends HttpServlet{
	private static final long serialVersionUID = 1L;
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		
		BookBean bb = new BookBean();
		
		bb.setbCode(Integer.parseInt(req.getParameter("bCode")));
		bb.setbName(req.getParameter("bName"));
		bb.setbPrice(Integer.parseInt(req.getParameter("bPrice")));
		bb.setbAuthor(req.getParameter("bAuthor"));
		
		BookAddDAO bd = new BookAddDAO();
		int k = bd.insertBookData(bb);
		
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
		
		if(k>0) {
			pw.print("<h2>Book Added Successfully..........</h2>");
			RequestDispatcher rd = req.getRequestDispatcher("addbook.html");
			rd.include(req, res);
		}
		else {
			pw.print("<h2>Book Added faild...</h2>");
			RequestDispatcher rd = req.getRequestDispatcher("addbook.html");
			rd.include(req, res);
		}
		
	}
}
