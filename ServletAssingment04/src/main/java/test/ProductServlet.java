package test;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/product")
public class ProductServlet extends HttpServlet{

	private static final long serialVersionUID = 1L;
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		String pId = req.getParameter("pId");
		String pName = req.getParameter("pName");
		String pPrice = req.getParameter("pPrice");
		String pQuentity = req.getParameter("pQuentity");
		
		res.setContentType("text/html");
		PrintWriter pw = res.getWriter();
		pw.print(pId);
		pw.print(pName);
		pw.print(pPrice);
		pw.print(pQuentity);
		
		RequestDispatcher rd = req.getRequestDispatcher("Input.html");
		rd.include(req, res);
	}
}
