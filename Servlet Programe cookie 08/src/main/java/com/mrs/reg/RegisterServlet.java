package com.mrs.reg;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@SuppressWarnings("serial")
@WebServlet("/reg")
public class RegisterServlet extends HttpServlet{
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		RegisterDAO rgDao = new RegisterDAO();
		RegisterBean rb = new RegisterBean();
		
		rb.setUname(req.getParameter("uname"));
		rb.setPword(req.getParameter("pword"));
		rb.setFname(req.getParameter("fname"));
		rb.setLname(req.getParameter("fname"));
		rb.setAddr(req.getParameter("addr"));
		rb.setMid(req.getParameter("mid"));
		rb.setPhno(req.getParameter("phno"));
		
		int k = rgDao.inserRaisterData(rb);
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
		
		if(k>0) {
			pw.print("User Ragister Successfully......");
			RequestDispatcher rd = req.getRequestDispatcher("login.html");
			rd.include(req, res);
		}
		else {
			pw.print("Ragister Failed......");
			RequestDispatcher rd = req.getRequestDispatcher("reg.html");
			rd.include(req, res);
		}
		
	}
}
