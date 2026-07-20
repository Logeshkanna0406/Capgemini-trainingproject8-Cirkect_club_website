package com.model;

public class Ticket {

    private int id;
    private String customername;
    private String mobile;
    private int tickets;
    private int matchid;

    public Ticket() {

    }

    public Ticket(String customername, String mobile, int tickets, int matchid) {
        this.customername = customername;
        this.mobile = mobile;
        this.tickets = tickets;
        this.matchid = matchid;
    }

    public Ticket(int id, String customername, String mobile, int tickets, int matchid) {
        this.id = id;
        this.customername = customername;
        this.mobile = mobile;
        this.tickets = tickets;
        this.matchid = matchid;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCustomername() {
        return customername;
    }

    public void setCustomername(String customername) {
        this.customername = customername;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public int getTickets() {
        return tickets;
    }

    public void setTickets(int tickets) {
        this.tickets = tickets;
    }

    public int getMatchid() {
        return matchid;
    }

    public void setMatchid(int matchid) {
        this.matchid = matchid;
    }
}