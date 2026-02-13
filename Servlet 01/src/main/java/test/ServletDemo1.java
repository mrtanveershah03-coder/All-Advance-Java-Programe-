package test;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;

@SuppressWarnings("serial")
@WebServlet("/dis")
public class ServletDemo1 extends GenericServlet{
	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		String pn = req.getParameter("pname");
		String pp = req.getParameter("pPrice");
		int pid = Integer.parseInt(req.getParameter("pId"));
		PrintWriter pw = res.getWriter();
		pw.print("Product---Name : " + pn);
		pw.print("Product---Price : " + pp);
		pw.print("Product---Id : " + pid);
		
	}
	
}
