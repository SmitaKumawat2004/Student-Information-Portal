package com.user.backend.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DBUtil {
	
	private  final String URL = "jdbc:mysql://localhost:3306/user";
	private final String USERNAME = "root";
	private final String PASSWORD = "root";
	private final String DRIVER = "com.mysql.cj.jdbc.Driver";

	public Connection getConnection() throws ClassNotFoundException, SQLException {
		Class.forName(DRIVER);
		Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
		System.out.println("Connection created successsfully");
		return connection;
	}
	
	public void close(Connection connection,PreparedStatement pstmt, ResultSet rs) throws SQLException {
		if(pstmt != null)
			pstmt.close();
		
		if(connection!=null)
			connection.close();
		
	}
	public static void main(String[] args) {
		DBUtil dbUtil = new DBUtil();
		try {
			dbUtil.getConnection();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
