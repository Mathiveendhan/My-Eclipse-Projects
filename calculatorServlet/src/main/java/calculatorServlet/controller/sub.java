package calculatorServlet.controller;

import java.io.IOException;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/sub")
public class sub  extends GenericServlet{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		String n1=req.getParameter("s1");
		String n2=req.getParameter("s2");
		
		int a=Integer.parseInt(n1);
		int b=Integer.parseInt(n2);
		
		res.getWriter().print("<h1>"+(a+b)+"</h1>");
	}

}
