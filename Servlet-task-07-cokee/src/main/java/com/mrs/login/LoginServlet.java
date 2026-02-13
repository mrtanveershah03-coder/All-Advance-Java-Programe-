package com.mrs.login;

import java.io.IOException;
import java.io.PrintWriter;

import com.mrs.register.JavaBean;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@SuppressWarnings("serial")
@WebServlet("/log")
public class LoginServlet extends HttpServlet{
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		
		LoginDAO ldo = new LoginDAO();
		JavaBean jb = ldo.getJavaBean(req);
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
		
		if(jb==null) {
			
			pw.print("Invalid User id and password........");
			RequestDispatcher  rd = req.getRequestDispatcher("login.html");
			rd.include(req, res);
		}
		else {
			
			pw.print("Login Secsessfully...");
			pw.print(jb);
			RequestDispatcher  rd = req.getRequestDispatcher("link.html");
			rd.include(req, res);
		}
		
		
	}
}
