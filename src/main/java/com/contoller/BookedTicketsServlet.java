package com.contoller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.model.Match;
import com.model.MatchDao;
import com.model.Ticket;
import com.model.TicketDao;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/bookedtickets")
public class BookedTicketsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("""
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Booked Tickets</title>

<style>

*{
margin:0;
padding:0;
box-sizing:border-box;
font-family:Arial;
}

body{
background:linear-gradient(135deg,#0f9b0f,#2c5364);
padding:40px;
}

h2{
color:white;
text-align:center;
margin-bottom:30px;
}

table{
width:95%;
margin:auto;
border-collapse:collapse;
background:white;
}

th{
background:#006400;
color:white;
padding:15px;
}

td{
padding:12px;
text-align:center;
border-bottom:1px solid #ddd;
}

tr:hover{
background:#f2f2f2;
}

.back{
text-align:center;
margin-top:30px;
}

.back a{
text-decoration:none;
background:red;
color:white;
padding:10px 20px;
border-radius:8px;
}

</style>

</head>

<body>

<h2>🎟 Booked Tickets</h2>

<table>

<tr>

<th>Customer</th>

<th>Mobile</th>

<th>Match</th>

<th>Venue</th>

<th>Tickets</th>

</tr>
""");

        TicketDao tdao = new TicketDao();

        MatchDao mdao = new MatchDao();

        List<Ticket> tickets = tdao.getAllTickets();

        for(Ticket t : tickets)
        {
            Match m = mdao.findById(t.getMatchid());

            out.println("<tr>");

            out.println("<td>"+t.getCustomername()+"</td>");

            out.println("<td>"+t.getMobile()+"</td>");

            out.println("<td>"+m.getTitle()+"</td>");

            out.println("<td>"+m.getVenue()+"</td>");

            out.println("<td>"+t.getTickets()+"</td>");

            out.println("</tr>");
        }

        out.println("""
</table>

<div class="back">

<a href="adminhome.html">⬅ Back</a>

</div>

</body>

</html>
""");

    }

}