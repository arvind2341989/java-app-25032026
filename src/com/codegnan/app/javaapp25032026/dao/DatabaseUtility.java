package com.codegnan.app.javaapp25032026.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseUtility {
	public static void loadDriverClass() {
		try {
			Class.forName("driver-class-name");
		} catch(ClassNotFoundException cnfEx) {
			cnfEx.printStackTrace();
		}
	}
	
	public static Connection createConnection() {
		Connection connection = null;
		
		try {
			loadDriverClass();
			connection = DriverManager.getConnection("db-connection-url", "db-username" ,"db-password");
		} catch(SQLException sqlEx) {
			sqlEx.printStackTrace();
		}
		
		return connection;
	}
	
	public static Statement createStatement(Connection connection) {
		Statement statement = null;
		
		try {
			statement = connection.createStatement();
		} catch(SQLException sqlEx) {
			sqlEx.printStackTrace();
		}
		
		return statement;
	}
	
	public static void closeConnection(Connection connection) {
		try {
			if (connection != null) {
				connection.close();
			}
		} catch(SQLException sqlEx) {
			sqlEx.printStackTrace();
		}
	}
	
	public static void closeStatement(Statement statement) {
		try {
			if (statement != null) {
				statement.close();
			}
		} catch(SQLException sqlEx) {
			sqlEx.printStackTrace();
		}
	}
	
	public static void closeResultSet(ResultSet resultSet) {
		try {
			if (resultSet != null) {
				resultSet.close();
			}
		} catch(SQLException sqlEx) {
			sqlEx.printStackTrace();
		}
	}
}