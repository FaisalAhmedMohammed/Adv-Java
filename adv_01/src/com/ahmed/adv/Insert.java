package com.ahmed.adv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Insert {
	public static void main(String[] args) {
		String databaseUrl = "jdbc:oracle:thin:@localhost:1521:orcl";
		String username = "system";
		String password = "tiger";
		Connection conn = null;
		Statement stmt = null;
		try {
			conn = DriverManager.getConnection(databaseUrl, username, password);
			System.out.println("Connection is established");
			stmt = conn.createStatement();
			System.out.println("statemtnt is created");
			String query = "insert into emp values(786,'RAHUL',7000.0,'10-SEP-2004',10)";
			int count = stmt.executeUpdate(query);
			System.out.println("Query is inserted");

		} catch (SQLException ex) {
			ex.printStackTrace();
		} finally {
			try {
				if (conn != null) {
					conn.close();
					System.out.println("Connection is  closed");
				}
				if (stmt != null) {
					stmt.close();
					System.out.println("Statement is closed");
				}
			} catch (SQLException ee) {
				ee.printStackTrace();
			}
		}
	}

}
