package com.util;
import java.sql.Connection;
import java.sql.DriverManager;

public  class  JdbcConnection {
	 
	private static final String url = "jdbc:mysql://localhost:3306/jdbc";
	private static final String username = "root";
	private static final String password = "sneha@123";
	
	public static Connection createConnection()  {
		
		Connection connection = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
      	 connection = DriverManager.getConnection(url, username, password);
			
			
			
			
			
			
		} catch (Exception e) {
			
			System.out.println(e.getMessage());
		}
		
		return connection;
		
		
	}

}
