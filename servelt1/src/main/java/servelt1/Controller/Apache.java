package servelt1.Controller;

import java.io.IOException;

import jakarta.servlet.Servlet;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/Apache")
public class Apache implements Servlet{
	
	public Apache() {
		System.out.println("Sample class loaded and object created");	
	}

	@Override
	public void init(ServletConfig config) throws ServletException {
		System.out.println("init() invoked and establish necessary connections");
		
	}

	@Override
	public ServletConfig getServletConfig() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		System.out.println("service() invoked, and accept the request and process the request and send response back to client");

		
	}

	@Override
	public String getServletInfo() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void destroy() {
		System.out.println("destroy() invokes and object will destroy by the container");

		
	}

}
