package com.ashokit.adv;

import java.lang.annotation.Repeatable;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DisplayRecordsFromBottom {
	public static void main(String[] args) {
		String databaserl = "jdbc:oracle:thin:@localhost:1521:orcl";
		String username = "system";
		String password = "tiger";
		Connection conn = null;
		Statement stmt = null;
		try {
			conn = DriverManager.getConnection(databaserl, username, password);
			stmt = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
			String query = "select * from emp";
			ResultSet rs = stmt.executeQuery(query);
			rs.afterLast();

			while (rs.previous()) {
				System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getDouble(3) + " " + rs.getDate(4)
						+ " " + rs.getInt(5));

			}
			System.out.println("=".repeat(50));
			rs.absolute(3);
			System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getDouble(3) + " " + rs.getDate(4) + " "
					+ rs.getInt(5));
			rs.close();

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
