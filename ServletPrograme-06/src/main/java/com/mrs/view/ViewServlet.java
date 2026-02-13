package com.mrs.view;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.mrs.BookBean;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/view.html")
public class ViewServlet extends HttpServlet{

	private static final long serialVersionUID = 1L;
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		viewProductDAO vpd = new viewProductDAO();
		List<BookBean> booklist = vpd.getBookList();
		
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
		
		for(int i = 0; i<booklist.size(); i++) {
			pw.print(booklist.get(i));
			
		}
		RequestDispatcher rd = req.getRequestDispatcher("index.html");
		rd.include(req, res);
	}

}
