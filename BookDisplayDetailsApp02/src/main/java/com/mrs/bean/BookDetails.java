package com.mrs.bean;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/dis")
public class BookDetails extends HttpServlet{

	private static final long serialVersionUID = 1L;

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		String bName = req.getParameter("Bname");
		String bAuthor = req.getParameter("bAuthor");
		double bPrice = Double.parseDouble(req.getParameter("BPrice"));
		int bQuentity = Integer.parseInt(req.getParameter("Bquan"));
		
		PrintWriter pw = res.getWriter();
		pw.print(bName);
		pw.print(bAuthor);
		pw.print(bPrice);
		pw.print(bQuentity);
	}
}
