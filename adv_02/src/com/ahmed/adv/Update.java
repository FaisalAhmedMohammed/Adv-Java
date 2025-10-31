package com.ahmed.adv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Update {
	public static void main(String[] args) {
		String databaseUrl = "jdbc:oracle:thin:@localhost:1521:orcl";
		String username = "system";
		String password = "tiger";
		Connection conn = null;
		Statement stmt = null;
		try {
			conn = DriverManager.getConnection(databaseUrl, username, password);
			stmt = conn.createStatement();
			String query = "UPDATE EMP SET SAL=1000 WHERE ENAME='RAHUL'";
			stmt.executeUpdate(query);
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
			} catch (SQLException ee) {
				ee.printStackTrace();
			}
		}
	}

}
