package com.mrs.view;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@SuppressWarnings("serial")
@WebServlet("/view")
public class ViewServlet extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		Cookie ck [] = req.getCookies();
		PrintWriter pw = resp.getWriter();
		resp.setContentType("text/html");
		
		if(ck[0].getValue() != null) {
			pw.println("welcome back " + ck[0].getValue());
			pw.print("see all books");
			RequestDispatcher rd = req.getRequestDispatcher("view.html");
			rd.include(req, resp);
		}
		else {
			pw.print("Session Expire ......");
			RequestDispatcher rd = req.getRequestDispatcher("login.html");
			rd.include(req, resp);
		}
		
	}
}
