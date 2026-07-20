package com.model;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConn {
	private static final String url="jdbc:mysql://localhost:3306/servelet";
    private static final String id="root";
    private static final String pass="Logesh@2005";
    public static Connection getcon()throws Exception{
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(url,id,pass);
    }
}
