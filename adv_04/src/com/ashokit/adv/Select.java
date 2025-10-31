package com.ashokit.adv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Select {
	public static void main(String[] args) {
		String databaseUrl = "jdbc:oracle:thin:@localhost:1521:orcl";
		String username = "system";
		String password = "tiger";
		Connection conn = null;
		Statement stmt = null;
		try {
			conn = DriverManager.getConnection(databaseUrl, username, password);
			stmt = conn.createStatement();
			String query = "SELECT * FROM EMP";
			ResultSet rs = stmt.executeQuery(query);
			while (rs.next()) {
				System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getDouble(3) + " " + rs.getDate(4)
						+ " " + rs.getInt(5));
			}
		} catch (SQLException ex) {
			ex.printStackTrace();
		} finally {
			try {
				if (conn != null) {
					conn.close();

				}
				if (stmt != null) {
					stmt.close();
				}
			} catch (SQLException eee) {
				eee.printStackTrace();
			}
		}
	}

}
