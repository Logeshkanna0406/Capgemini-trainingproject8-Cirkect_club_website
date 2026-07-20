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

@WebServlet("/playermatches")
public class PlayerMatchesServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");

		PrintWriter out = response.getWriter();

		out.println("""
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Match Schedule</title>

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
	font-size:35px;
}

table{

	width:90%;
	margin:auto;
	border-collapse:collapse;
	background:white;
	border-radius:10px;
	overflow:hidden;
	box-shadow:0px 8px 20px rgba(0,0,0,.35);

}

th{

	background:#006400;
	color:white;
	padding:15px;
	font-size:18px;

}

td{

	padding:15px;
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
	color:white;
	background:red;
	padding:10px 20px;
	border-radius:8px;
	font-weight:bold;

}

.back a:hover{

	background:darkred;

}

</style>

</head>

<body>

<h2>🏏 Match Schedule</h2>

<table>

<tr>

<th>Match Title</th>

<th>Match Date</th>

<th>Venue</th>

</tr>
""");

		List<Match> matches = new MatchDao().retrieve();

		for(Match m : matches)
		{
			out.println("<tr>");

			out.println("<td>"+m.getTitle()+"</td>");

			out.println("<td>"+m.getMdate()+"</td>");

			out.println("<td>"+m.getVenue()+"</td>");

			out.println("</tr>");
		}

		out.println("""
</table>

<div class="back">

<a href="playerhome.html">⬅ Back</a>

</div>

</body>

</html>
""");
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		doGet(request, response);

	}
}