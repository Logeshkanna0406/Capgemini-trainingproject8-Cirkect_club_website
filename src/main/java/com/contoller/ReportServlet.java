package com.contoller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.model.Match;
import com.model.MatchDao;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/reports")
public class ReportServlet extends HttpServlet {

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
<title>Match Report</title>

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
font-size:34px;
}

table{
width:95%;
margin:auto;
background:white;
border-collapse:collapse;
box-shadow:0 8px 20px rgba(0,0,0,.35);
}

th{
background:#006400;
color:white;
padding:15px;
}

td{
padding:14px;
text-align:center;
border-bottom:1px solid #ddd;
}

tr:hover{
background:#f2f2f2;
}

.back{
margin-top:30px;
text-align:center;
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

<h2>📊 Match Report</h2>

<table>

<tr>

<th>Match</th>

<th>Venue</th>

<th>Total Tickets</th>

<th>Booked Tickets</th>

<th>Remaining Tickets</th>

</tr>
""");

        MatchDao dao = new MatchDao();

        List<Match> matches = dao.retrieve();

        for(Match m : matches)
        {
            int remaining = dao.getRemainingTickets(m.getid());

            int booked = m.gettotaltickets() - remaining;

            out.println("<tr>");

            out.println("<td>"+m.getTitle()+"</td>");

            out.println("<td>"+m.getVenue()+"</td>");

            out.println("<td>"+m.gettotaltickets()+"</td>");

            out.println("<td>"+booked+"</td>");

            out.println("<td>"+remaining+"</td>");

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