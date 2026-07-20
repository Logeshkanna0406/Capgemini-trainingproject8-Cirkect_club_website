package com.model;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MatchDao {
    public void storeMatch(Match match)throws SQLException,Exception{
    	String qry="insert into matchinfo(title,mdate,venue,totaltickets)"+"values(?,?,?,?)";
    	try(PreparedStatement pst=
    			DBConn.getcon().prepareStatement(qry)){
    	
    		pst.setString(1,match.getTitle());
    		pst.setDate(2,Date.valueOf(match.getMdate()));
    		pst.setString(3,match.getVenue());
    		pst.setInt(4,match.gettotaltickets());
    		pst.executeUpdate();
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    }
    public List<Match> retrieve(){
    	String qry = "SELECT id, title, mdate, venue, totaltickets FROM matchinfo";
		List<Match> matches = new ArrayList<>();
		try(PreparedStatement pst = 
				DBConn.getcon().prepareStatement(qry)){
		ResultSet rs = pst.executeQuery();
		while(rs.next()) {
			matches.add(new Match(rs.getInt(1),rs.getString(2), rs.getString(4), rs.getDate(3).toLocalDate(),  rs.getInt("totaltickets")));
		}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return matches;
	}

	

	public void delete(int id)
	{
	    try
	    {
	        PreparedStatement pst =
	        DBConn.getcon().prepareStatement(
	        "DELETE FROM ticketinfo WHERE matchid=?");

	        pst.setInt(1, id);

	        pst.executeUpdate();

	        pst =
	        DBConn.getcon().prepareStatement(
	        "DELETE FROM matchinfo WHERE id=?");

	        pst.setInt(1, id);

	        pst.executeUpdate();

	    }
	    catch(Exception e)
	    {
	        e.printStackTrace();
	    }
	}
	public Match findById(int id)
	{
	    Match match = null;

	    String qry = "select * from matchinfo where id=?";

	    try(PreparedStatement pst =
	            DBConn.getcon().prepareStatement(qry))
	    {

	        pst.setInt(1, id);

	        ResultSet rs = pst.executeQuery();

	        if(rs.next())
	        {
	            match = new Match(
	                    rs.getInt("id"),
	                    rs.getString("title"),
	                    rs.getString("venue"),
	                    rs.getDate("mdate").toLocalDate(),rs.getInt("totaltickets"));
	        }

	    }
	    catch(Exception e)
	    {
	        e.printStackTrace();
	    }

	    return match;
	}
	
	public void update(Match match)
	{
	   
	    		String qry =
	    		"UPDATE matchinfo SET title=?, mdate=?, venue=?, totaltickets=? WHERE id=?";

	    try(PreparedStatement pst =
	            DBConn.getcon().prepareStatement(qry))
	    {

	        pst.setString(1, match.getTitle());
	        pst.setDate(2, Date.valueOf(match.getMdate()));
	        pst.setString(3, match.getVenue());
	        pst.setInt(4, match.gettotaltickets());
	        pst.setInt(5, match.getid());

	        pst.executeUpdate();

	    }
	    catch(Exception e)
	    {
	        e.printStackTrace();
	    }
	}
	public int getRemainingTickets(int matchId)
	{
	    int total = 0;
	    int booked = 0;

	    try
	    {
	        PreparedStatement pst =
	        DBConn.getcon().prepareStatement(
	        "SELECT totaltickets FROM matchinfo WHERE id=?");

	        pst.setInt(1, matchId);

	        ResultSet rs = pst.executeQuery();

	        if(rs.next())
	        {
	            total = rs.getInt("totaltickets");
	        }

	        pst = DBConn.getcon().prepareStatement(
	        "SELECT IFNULL(SUM(tickets),0) FROM ticketinfo WHERE matchid=?");

	        pst.setInt(1, matchId);

	        rs = pst.executeQuery();

	        if(rs.next())
	        {
	            booked = rs.getInt(1);
	        }

	    }
	    catch(Exception e)
	    {
	        e.printStackTrace();
	    }

	    return total - booked;
	}
}