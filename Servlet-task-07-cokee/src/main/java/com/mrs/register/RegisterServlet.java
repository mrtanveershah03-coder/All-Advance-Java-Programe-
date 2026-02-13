package com.mrs.register;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/reg")
public class RegisterServlet extends HttpServlet{

	private static final long serialVersionUID = 1L;
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		
		JavaBean jb = new JavaBean();
		jb.setId(Integer.parseInt(req.getParameter("id")));
		jb.setfName(req.getParameter("fName"));
		jb.setlName(req.getParameter("lName"));
		jb.setMailId(req.getParameter("mailId"));
		jb.setPass(Integer.parseInt(req.getParameter("pass")));
		
		RegDAO rDao = new RegDAO();
		int k = rDao.getRagister(jb);
		
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
		
		if(k>0) {
			pw.print("<h2>User Ragister Successfully.....</h2>");
			RequestDispatcher rd = req.getRequestDispatcher("login.html");
			rd.include(req, res);
		}
		else {
			pw.print("<h2>User Ragister Failed.....</h2>");
			RequestDispatcher rd = req.getRequestDispatcher("login.html");
			rd.include(req, res);
		}
		
	}
	
}
