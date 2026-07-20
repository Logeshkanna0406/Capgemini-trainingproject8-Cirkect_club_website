package com.contoller;

import java.io.IOException;

import com.model.MatchDao;
import com.model.Ticket;
import com.model.TicketDao;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/bookticketconfirm")
public class BookTicketConfirmServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int matchid = Integer.parseInt(request.getParameter("matchid"));

        String name = request.getParameter("customername");

        String mobile = request.getParameter("mobile");

        String ticketStr = request.getParameter("tickets");

        if(name == null || name.trim().isEmpty())
        {
            response.sendRedirect("bookticket?id="+matchid+"&error=name");
            return;
        }

        if(mobile == null || mobile.trim().isEmpty())
        {
            response.sendRedirect("bookticket?id="+matchid+"&error=phone");
            return;
        }

        if(!mobile.matches("\\d{10}"))
        {
            response.sendRedirect("bookticket?id="+matchid+"&error=invalidphone");
            return;
        }

        if(ticketStr == null || ticketStr.trim().isEmpty())
        {
            response.sendRedirect("bookticket?id="+matchid+"&error=tickets");
            return;
        }

        int tickets = Integer.parseInt(ticketStr);

        MatchDao dao = new MatchDao();

        int remaining = dao.getRemainingTickets(matchid);

        if(tickets > remaining)
        {
            response.sendRedirect("bookticket?id="+matchid+"&error=notavailable");
            return;
        }

        Ticket ticket = new Ticket();

        ticket.setMatchid(matchid);
        ticket.setCustomername(name);
        ticket.setMobile(mobile);
        ticket.setTickets(tickets);

        TicketDao tdao = new TicketDao();

        tdao.storeTicket(ticket);

        response.sendRedirect("bookticket?id="+matchid+"&success=1");

    }
}