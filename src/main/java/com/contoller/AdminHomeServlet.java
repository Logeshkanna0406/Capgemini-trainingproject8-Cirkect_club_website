package com.contoller;



import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/adminhome")
public class AdminHomeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if(session == null || session.getAttribute("role") == null)
        {
            response.sendRedirect("adminlogin.html");
            return;
        }

        String username = (String) session.getAttribute("username");

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("<h1>Welcome " + username + "</h1>");
        out.println("<h2>Admin Dashboard</h2>");

        out.println("<hr>");

        out.println("<a href='addform.html'>➕ Add Match</a><br><br>");

        out.println("<a href='viewmatches'>👀 View Matches</a><br><br>");

        out.println("<a href='bookedtickets'>🎟 View Booked Tickets</a><br><br>");

        out.println("<a href='logout'>🚪 Logout</a>");

    }

}