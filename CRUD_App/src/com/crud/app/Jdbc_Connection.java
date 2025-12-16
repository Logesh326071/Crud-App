package com.crud.app;

import java.sql.Connection;
import java.sql.DriverManager;

public class Jdbc_Connection {

	public static Connection connection() {
		final String url="jdbc:mysql://localhost:3306/crud_app";
		final String username="root";
		final String password="root";
		
		Connection con=null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection(url, username, password);
		} catch (Exception e) {
			System.out.println("Connection Failed....!"+e.getMessage());
		}
		
		return con;
	}

}
