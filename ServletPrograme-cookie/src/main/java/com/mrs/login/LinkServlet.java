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

@WebServlet("/link.html")
public class LinkServlet extends HttpServlet{

	private static final long serialVersionUID = 1L;
	
	@Override
	protected void doHead(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		Cookie ck [] = req.getCookies();
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
		if(ck==null) {
			pw.print("session expire try again");
			ck[0].setMaxAge(0);
			RequestDispatcher rd = req.getRequestDispatcher("login.html");
			rd.include(req, res);
		}
		else {
			pw.print("Hello " + ck[0].getValue());
			RequestDispatcher rd = req.getRequestDispatcher("link.html");
			rd.include(req, res);
		}
	}
	
}
