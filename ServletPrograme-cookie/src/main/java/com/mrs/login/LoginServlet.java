package com.mrs.login;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class LoginServlet extends HttpServlet{

	private static final long serialVersionUID = 1L;
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		
		
		LoginDAO ldo = new LoginDAO();
		Model mod = ldo.chekModel(req);
		
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
		
		System.out.println(mod);
		if(mod==null) {
			pw.print("Invalid User Name Pass word");
			RequestDispatcher rd = req.getRequestDispatcher("Login.html");
			rd.include(req, res);
		}
		
		else {
			pw.print("Login Successfully....");
			Cookie ck = new Cookie("UserName", mod.getfName());
			res.addCookie(ck);
			RequestDispatcher rd = req.getRequestDispatcher("link.html");
			rd.include(req, res);
		}
	}
	
}
