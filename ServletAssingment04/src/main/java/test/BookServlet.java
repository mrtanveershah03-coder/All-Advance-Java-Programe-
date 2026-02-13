package test;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/bk")
public class BookServlet extends HttpServlet{
	
	private static final long serialVersionUID = 1L;
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		String bName = req.getParameter("bname");
		String bprice = req.getParameter("bprice");
		String bauthor = req.getParameter("bauthor");
		res.setContentType("text/html");
		
		PrintWriter pw = res.getWriter();
		pw.print("Book Name : "+bName);
		pw.print("Book Price : "+bprice);
		pw.print("Book Author : "+bauthor);
		
//		RequestDispatcher rd = req.getRequestDispatcher("Input.html");
//		rd.include(req, res);
		
		
	}

}
