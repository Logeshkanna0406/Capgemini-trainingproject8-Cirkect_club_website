package com.contoller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

import com.model.Match;
import com.model.MatchDao;

@WebServlet("/editcontroller")
public class editcontroller extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		int id = Integer.parseInt(request.getParameter("id"));

		Match m = new MatchDao().findById(id);

		String error = request.getParameter("error");

		response.setContentType("text/html");

		PrintWriter out = response.getWriter();

		out.println("""
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Match</title>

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
	width:450px;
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

.error{
	color:red;
	text-align:center;
	font-weight:bold;
	margin-bottom:20px;
}

label{
	display:block;
	font-weight:bold;
	margin-bottom:8px;
	color:#333;
}

input,select{
	width:100%;
	padding:12px;
	margin-bottom:20px;
	border:2px solid #ccc;
	border-radius:8px;
	font-size:16px;
}

input:focus,
select:focus{
	border-color:#0f9b0f;
	outline:none;
}

input[type=submit]{
	background:#0f9b0f;
	color:white;
	border:none;
	cursor:pointer;
	font-size:18px;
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

<h2>🏏 Update Match</h2>

""");

		// Validation Messages

		if(error != null)
		{
			if(error.equals("date"))
			{
				out.println("<p class='error'>❌ Please select a future date.</p>");
			}

			if(error.equals("title"))
			{
				out.println("<p class='error'>❌ Please enter match title.</p>");
			}
		}

		out.println("<form action='updatematch' method='post'>");

		out.println("<input type='hidden' name='id' value='"+m.getid()+"'>");

		out.println("<label>Match Title</label>");

		out.println("<input type='text' name='title' value='"+m.getTitle()+"'>");

		out.println("<label>Venue</label>");

		out.println("<select name='venue'>");

		String[] cities = {
		    "Chennai",
		    "Coimbatore",
		    "Madurai",
		    "Trichy",
		    "Salem",
		    "Erode",
		    "Tiruppur",
		    "Vellore",
		    "Thanjavur",
		    "Thoothukudi",
		    "Karur",
		    "Namakkal"
		};

		for(String city : cities)
		{
		    if(city.equals(m.getVenue()))
		    {
		        out.println("<option value='"+city+"' selected>"+city+"</option>");
		    }
		    else
		    {
		        out.println("<option value='"+city+"'>"+city+"</option>");
		    }
		}

		out.println("</select>");

		out.println("<label>Total Tickets</label>");

		out.println("<input type='number' name='totaltickets' value='"
		        + m.gettotaltickets()
		        + "' min='1' required>");

		out.println("<label>Match Date</label>");

		out.println("<input type='date' name='mdate' value='"+m.getMdate()+"' required>");

		out.println("<input type='submit' value='Update Match'>");

		out.println("</form>");

		out.println("<div class='back'>");
		out.println("<a href='edit'>⬅ Back</a>");
		out.println("</div>");

		out.println("</div>");
		out.println("</body>");
		out.println("</html>");
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		doGet(request, response);
	}
}