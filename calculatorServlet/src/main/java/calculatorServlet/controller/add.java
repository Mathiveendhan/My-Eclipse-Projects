package calculatorServlet.controller;

import java.io.IOException;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/add")
public class add extends GenericServlet{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		String s1=req.getParameter("n1");
		String s2=req.getParameter("n2");
		int a=Integer.parseInt(s1);
		int b=Integer.parseInt(s2);
		
//		System.out.println(a+b);
		res.getWriter().print("<h1>"+(a+b)+"</h1>");
	}

}
