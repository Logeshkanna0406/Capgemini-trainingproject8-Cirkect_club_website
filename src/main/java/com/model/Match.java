package com.model;

import java.sql.Date;
import java.time.LocalDate;

public class Match {
	private int id;
 private String title;
 private String venue;
 private LocalDate mdate;
 private int totaltickets;
 public Match() {
	 
 }
 public Match(String title, String venue, LocalDate mdate,int totaltickets) {
		super();
		
		this.title = title;
		this.venue = venue;
		this.mdate = mdate;
		this.totaltickets=totaltickets;
	 }
 public Match(int id,String title, String venue, LocalDate mdate,int totaltickets) {
	super();
	this.id=id;
	this.title = title;
	this.venue = venue;
	this.mdate = mdate;
	this.totaltickets=totaltickets;
 }
 public int getid() {
	return id;
 }
 public void setid(int id) {
	this.id = id;
 }
 public String getTitle() {
	return title;
 }
 public void setTitle(String title) {
	this.title = title;
 }
 public String getVenue() {
	return venue;
 }
 public void setVenue(String venue) {
	this.venue = venue;
 }
 public LocalDate getMdate() {
	return mdate;
 }
 public void setMdate(LocalDate date) {
	this.mdate = date;
 }
 public int gettotaltickets() {
	return totaltickets;
 }
 public void settotaltickets( int totaltickets) {
this.totaltickets=totaltickets;
 }
 
}
