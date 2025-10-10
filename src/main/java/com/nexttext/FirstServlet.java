package com.nexttext;

import java.io.IOException;

import javax.servlet.Servlet;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

public class FirstServlet  implements Servlet{
	
	ServletConfig  scg;

	public void  init(ServletConfig scg) {
		this.scg=scg;
		System.out.println("create object");
	}
	
	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		// TODO Auto-generated method stub
		System.out.println("servicing ...----------");
		
		 res.setContentType("text/html");
		    res.getWriter().println("<h1>Hello Varun, Servlet is working!</h1>");
	}
	
	public void destroy() {
		System.out.println("Destroy");
	}
	
	public ServletConfig getServletConfig (){
		return this.scg;
		
	}
	
	@Override
	public String getServletInfo() {
		return "this servlet created by varun";
		
	}

	


	

	
	

}
