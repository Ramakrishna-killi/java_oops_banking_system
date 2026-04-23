package com.bankapp.config;

import java.sql.Connection;
import java.sql.DriverManager;

public class DbConnection {
	private static Connection connection;

	private DbConnection() {
	};

	public static Connection getConnection() throws Exception {
		if (connection == null || connection.isClosed()) {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection = DriverManager.getConnection("jdbc:mysql://localhost:3307/bankdb", "root", "root");
		}
		return connection;

	}
}
