package com.mrs;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/view.html")
public class viewServlet extends HttpServlet{
	ProductBean pb;
	private static final long serialVersionUID = 1L;
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		ViweDAO wd = new ViweDAO();
		
//		ProductBean pb = new ProductBean();
		
		List<ProductBean> plist = wd.ViewData();
		
		res.setContentType("text/html");
		PrintWriter pw = res.getWriter();
//		pw.print("<br>"+ plist.toString());
		
		for(int i = 0; i<plist.size(); i++) {
			pw.print(plist.get(i)+"<br><br>");
		}
		
		RequestDispatcher rd = req.getRequestDispatcher("choice.html");
		rd.include(req, res);
		
	}


}
