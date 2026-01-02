package com.util.DBconnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {
	static String URL;
	static String USERNAME;
	static String PASSWORD;
	static Connection con = null;
	
	static {
		URL = "jdbc:mysql://localhost:3306/foodapp";
		USERNAME = "root";
		PASSWORD = "1319";
		
	}
	
	public static  Connection getConnection() {
		try{
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection(URL,USERNAME,PASSWORD);
		}catch(ClassNotFoundException CNFE){
			CNFE.printStackTrace();
		}catch (SQLException SQE) {
			SQE.printStackTrace();
		}
		return con;
		
	}

}
