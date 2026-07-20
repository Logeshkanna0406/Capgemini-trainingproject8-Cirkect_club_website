package com.contoller;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.model.Match;
import com.model.MatchDao;

@WebServlet("/edit")
public class edit extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String success = request.getParameter("success");
        String delete = request.getParameter("delete");

        out.println("""
<!DOCTYPE html>
<html>
<head>
<title>Manage Matches</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:Arial, Helvetica, sans-serif;
}

body{
    background:linear-gradient(135deg,#0f9b0f,#2c5364);
    min-height:100vh;
    padding:40px;
}

h2{
    text-align:center;
    color:white;
    margin-bottom:30px;
}

table{
    width:90%;
    margin:auto;
    border-collapse:collapse;
    background:white;
    box-shadow:0 8px 20px rgba(0,0,0,.3);
}

th{
    background:#006400;
    color:white;
    padding:15px;
}

td{
    padding:15px;
    text-align:center;
    border-bottom:1px solid #ddd;
}

tr:hover{
    background:#f5f5f5;
}

.btn{
    text-decoration:none;
    color:white;
    background:#0f9b0f;
    padding:8px 16px;
    border-radius:5px;
}

.deletebtn{
    text-decoration:none;
    color:white;
    background:#d32f2f;
    padding:8px 16px;
    border-radius:5px;
}

.message{
    width:90%;
    margin:20px auto;
    padding:15px;
    border-radius:8px;
    text-align:center;
    font-weight:bold;
}

.success{
    background:#d4edda;
    color:#155724;
}

.delete{
    background:#f8d7da;
    color:#721c24;
}

.back{
    text-align:center;
    margin-top:30px;
}

.back a{
    color:white;
    background:red;
    text-decoration:none;
    padding:10px 20px;
    border-radius:8px;
}

</style>

</head>

<body>

<h2>🏏 Manage Matches</h2>
""");

        if(success != null) {
            out.println("<div class='message success'>✅ Match Updated Successfully</div>");
        }

        if(delete != null) {
            out.println("<div class='message delete'>🗑️ Match Deleted Successfully</div>");
        }

        out.println("""
<table>
<tr>
<th>Title</th>
<th>Date</th>
<th>Venue</th>
<th>Total Tickets</th>
<th>Update</th>
<th>Delete</th>
</tr>
""");

        List<Match> matches = new MatchDao().retrieve();

        for(Match m : matches) {

            out.println("<tr>");

            out.println("<td>"+m.getTitle()+"</td>");

            out.println("<td>"+m.getMdate()+"</td>");

            out.println("<td>"+m.getVenue()+"</td>");
            out.println("<td>"+m.gettotaltickets()+"</td>");

            out.println("<td><a class='btn' href='editcontroller?id="+m.getid()+"'>Update</a></td>");

            out.println("<td><a class='deletebtn' href='delete?id="+m.getid()+"'>Delete</a></td>");

            out.println("</tr>");
        }

        out.println("""
</table>

<div class="back">
<a href="adminhome.html">⬅ Back to Dashboard</a>
</div>

</body>
</html>
""");
    }

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}