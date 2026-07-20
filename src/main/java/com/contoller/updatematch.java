package com.contoller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;

import com.model.Match;
import com.model.MatchDao;

/**
 * Servlet implementation class updatematch
 */
@WebServlet("/updatematch")
public class updatematch extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
   

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    int id = Integer.parseInt(request.getParameter("id"));

	    String title = request.getParameter("title");
	    String venue = request.getParameter("venue");
	    LocalDate date = LocalDate.parse(request.getParameter("mdate"));
	    int totaltickets = Integer.parseInt(request.getParameter("totaltickets"));

	    if(title.trim().isEmpty()) {
	        response.sendRedirect("editcontroller?id=" + id + "&error=title");
	        return;
	    }

	    if(date.isBefore(LocalDate.now())) {
	        response.sendRedirect("editcontroller?id=" + id + "&error=date");
	        return;
	    }

	    Match match = new Match(id, title, venue, date, totaltickets);

	    new MatchDao().update(match);

	    response.sendRedirect("edit?success=1");
	}
}
