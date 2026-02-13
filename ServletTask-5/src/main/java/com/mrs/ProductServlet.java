package com.mrs;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ad")
public class ProductServlet extends HttpServlet{

	private static final long serialVersionUID = 1L;
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		
		ProductBean pb = new ProductBean();
		pb.setId(Integer.parseInt(req.getParameter("pId")));
		pb.setName(req.getParameter("pName"));
		pb.setPrice(Integer.parseInt(req.getParameter("pPrice")));
		pb.setQty(Integer.parseInt(req.getParameter("pQty")));
		
		ProductDAO pDAO = new ProductDAO();
		int k = pDAO.InsertData(pb);
		res.setContentType("text/html");
		PrintWriter pw = res.getWriter();
		
		if(k>0) {
			pw.print("Data Inserted Successfully...........");
			RequestDispatcher rd = req.getRequestDispatcher("choice.html");
			rd.include(req, res);
		}
		else {
			pw.print("Data Inserted failed....");
			RequestDispatcher rd = req.getRequestDispatcher("choice.html");
			rd.include(req, res);
		}
		
	}
}
