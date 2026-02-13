package com.mrs;


import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;


import java.io.IOException;
import java.io.PrintWriter;


@WebFilter("/log")
public class FilterServlet implements Filter{

	@Override
	public void doFilter(ServletRequest req, ServletResponse res, FilterChain fc)
			throws IOException, ServletException {
		
		UsersModel um = new UsersModel();
		um.setUSERNAME(req.getParameter("Uname"));
		um.setPASSWORD(Integer.parseInt(req.getParameter("pass")));
		LoginDAO ld = new LoginDAO();
		String s = ld.ChekUerPresent(um);
		
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
		
		if(s==null) {
			pw.print("Invalid User Name Password.......");
			RequestDispatcher rd = req.getRequestDispatcher("input.html");
			rd.include(req, res);
		}
		else {
			System.out.println(s);
			req.setAttribute("FirstName", s);
			fc.doFilter(req, res);
		}
	}
	
}
