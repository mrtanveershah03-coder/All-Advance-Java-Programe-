package com.mrs.login;

import java.io.IOException;
import java.io.PrintWriter;

import com.mrs.reg.RegisterBean;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@SuppressWarnings("serial")
@WebServlet("/login")
public class LoginServlet extends HttpServlet{
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		LoginDAO ldao = new LoginDAO();
		RegisterBean rb= new RegisterBean();
		rb.setUname(req.getParameter("uName"));
		rb.setPword(req.getParameter("uPass"));
		int k= ldao.getRegisterBean(rb);
		System.out.println(k);
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
		
		if(k>0) {
		
			Cookie ck = new Cookie("UserName", rb.getUname());
			res.addCookie(ck);
			pw.println("<h3>Welcome to Login " + rb.getUname()+"</h3>");
			RequestDispatcher rd = req.getRequestDispatcher("link.html");
			rd.include(req, res);
		}
		else {
			pw.println("<h3>Invalid User Name PassWord try Again...</h3>" + rb.getUname()+"</h3>");
			RequestDispatcher rd = req.getRequestDispatcher("login.html");
			rd.include(req, res);
		}
		
	}
	
}
