package com.contoller;

import java.io.IOException;
import java.io.PrintWriter;

import com.model.Match;
import com.model.MatchDao;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/bookticket")
public class BookTicketServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        Match match = new MatchDao().findById(id);

        String success = request.getParameter("success");
        String error = request.getParameter("error");

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("""
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Book Tickets</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:Arial, Helvetica, sans-serif;
}

body{
    height:100vh;
    display:flex;
    justify-content:center;
    align-items:center;
    background:linear-gradient(135deg,#0f9b0f,#2c5364);
}

.container{
    width:460px;
    background:white;
    padding:35px;
    border-radius:15px;
    box-shadow:0px 8px 25px rgba(0,0,0,.35);
}

h2{
    text-align:center;
    color:#006400;
    margin-bottom:20px;
}

.message{
    text-align:center;
    font-weight:bold;
    margin-bottom:20px;
    font-size:16px;
}

.success{
    color:green;
}

.error{
    color:red;
}

label{
    display:block;
    font-weight:bold;
    margin-bottom:8px;
    color:#333;
}

input{
    width:100%;
    padding:12px;
    margin-bottom:20px;
    border:2px solid #ccc;
    border-radius:8px;
    font-size:16px;
}

input:focus{
    border-color:#0f9b0f;
    outline:none;
}

input[type=submit]{
    background:#0f9b0f;
    color:white;
    border:none;
    cursor:pointer;
    font-size:18px;
    transition:.3s;
}

input[type=submit]:hover{
    background:#0b7d0b;
}

.back{
    text-align:center;
    margin-top:15px;
}

.back a{
    text-decoration:none;
    color:#0f9b0f;
    font-weight:bold;
}

.back a:hover{
    color:red;
}

</style>

</head>

<body>

<div class="container">

<h2>🎟 Book Tickets</h2>
""");

        if(success != null)
        {
            out.println("<p class='message success'>");
            out.println("✅ Ticket Booked Successfully!<br>");
            out.println("🎉 Enjoy the Match and Have a Great Time!");
            out.println("</p>");
        }

        if(error != null)
        {
            if(error.equals("name"))
                out.println("<p class='message error'>❌ Please enter your name.</p>");

            if(error.equals("phone"))
                out.println("<p class='message error'>❌ Please enter your mobile number.</p>");

            if(error.equals("invalidphone"))
                out.println("<p class='message error'>❌ Mobile number must contain exactly 10 digits.</p>");

            if(error.equals("tickets"))
                out.println("<p class='message error'>❌ Please enter number of tickets.</p>");

            if(error.equals("notavailable"))
                out.println("<p class='message error'>❌ Sorry! Requested tickets are not available.</p>");
        }

        out.println("<form action='bookticketconfirm' method='post'>");

        out.println("<input type='hidden' name='matchid' value='"+match.getid()+"'>");

        out.println("<label>Match</label>");
        out.println("<input type='text' value='"+match.getTitle()+"' readonly>");

        out.println("<label>Venue</label>");
        out.println("<input type='text' value='"+match.getVenue()+"' readonly>");

        out.println("<label>Match Date</label>");
        out.println("<input type='text' value='"+match.getMdate()+"' readonly>");

        out.println("<label>Your Name</label>");
        out.println("<input type='text' name='customername' placeholder='Enter Your Name'>");

        out.println("<label>Mobile Number</label>");
        out.println("<input type='text' name='mobile' placeholder='Enter 10 Digit Mobile Number'>");

        out.println("<label>Number of Tickets</label>");
        out.println("<input type='number' name='tickets' min='1' placeholder='Enter Number of Tickets'>");

        out.println("<input type='submit' value='Book Tickets'>");

        out.println("</form>");

        out.println("<div class='back'>");
        out.println("<a href='viewmatches'>⬅ Back to Matches</a>");
        out.println("</div>");

        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}