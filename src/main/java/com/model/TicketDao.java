package com.model;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TicketDao {

    public void storeTicket(Ticket ticket)
    {
        String qry = "INSERT INTO ticketinfo(customername,mobile,tickets,matchid) VALUES(?,?,?,?)";

        try(PreparedStatement pst =
                DBConn.getcon().prepareStatement(qry))
        {

            pst.setString(1, ticket.getCustomername());

            pst.setString(2, ticket.getMobile());

            pst.setInt(3, ticket.getTickets());

            pst.setInt(4, ticket.getMatchid());

            pst.executeUpdate();

        }
        catch(SQLException e)
        {
            e.printStackTrace();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
    public List<Ticket> getAllTickets()
    {
        List<Ticket> list = new ArrayList<>();

        String qry = "SELECT * FROM ticketinfo";

        try(PreparedStatement pst =
                DBConn.getcon().prepareStatement(qry))
        {
            ResultSet rs = pst.executeQuery();

            while(rs.next())
            {
                Ticket ticket = new Ticket(
                        rs.getInt("id"),
                        rs.getString("customername"),
                        rs.getString("mobile"),
                        rs.getInt("tickets"),
                        rs.getInt("matchid"));

                list.add(ticket);
            }

        }
        catch(Exception e)
        {
            e.printStackTrace();
        }

        return list;
    }

}