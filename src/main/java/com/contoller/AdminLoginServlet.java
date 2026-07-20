package com.contoller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/adminlogin")
public class AdminLoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request,
	        HttpServletResponse response)
	        throws ServletException, IOException {

	    String username = request.getParameter("username");
	    String password = request.getParameter("password");

	    if(username.equals("admin") && password.equals("123"))
	    {
	        HttpSession session = request.getSession();

	        session.setAttribute("username", username);
	        session.setAttribute("role", "admin");

	        session.setMaxInactiveInterval(600);

	        response.sendRedirect("adminhome.html");
	    }
	    else
	    {
	        response.sendRedirect("adminlogin.html?error=1");
	    }

	}
	}
	
