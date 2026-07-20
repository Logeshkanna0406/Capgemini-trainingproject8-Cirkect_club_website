package com.contoller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.model.Match;
import com.model.MatchDao;


@WebServlet("/addCon")
public class AddContoller extends HttpServlet {
	private static final long serialVersionUID = 1L;

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String title =request.getParameter("Title");
		String date =request.getParameter("mdate");
		String venue =request.getParameter("venue");
		LocalDate mdate=LocalDate.parse(date);
		int totaltickets =
				Integer.parseInt(request.getParameter("totaltickets"));
		List<String> errMsg=new ArrayList<String>();
		if(title.length()==0) {
			errMsg.add("Enter title");
		}
		if(venue.equals("")) {
		    errMsg.add("Choose any city");
		}
		if(mdate.isBefore(LocalDate.now())) {
		    response.sendRedirect("addform.html?error=date");
		    return;
		}
		request.setAttribute("Title", title);
		Match match=new Match(title,venue,mdate,totaltickets);
		MatchDao dao=new MatchDao();
		try{
			dao.storeMatch(match);
		}catch(Exception e) {
			e.printStackTrace();
		}
		response.sendRedirect("addform.html?success=1");
		// TODO Auto-generated method stub
	}

}
