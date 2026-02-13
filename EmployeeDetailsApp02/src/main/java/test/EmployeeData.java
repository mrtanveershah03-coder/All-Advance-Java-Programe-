package test;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/dis")
public class EmployeeData extends HttpServlet{
	
	private static final long serialVersionUID = 1L;

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		String eName = req.getParameter("eName");
		int eId = Integer.parseInt(req.getParameter("eNumber"));
		double salary = Double.parseDouble(req.getParameter("eSalary"));
		
		PrintWriter pw = res.getWriter();
		pw.print(eName);
		pw.print(eId);
		pw.print(salary);
	}
}
