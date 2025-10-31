package com.ashokit.adv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class UsingTryWithResources {
	public static void main(String[] args) {
		String database = "jdbc:oracle:thin:@localhost:1521:orcl";
		String username = "system";
		String password = "tiger";

		try (Connection conn = DriverManager.getConnection(database, username, password);
				Statement stmt = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE)) {
			ResultSet rs = stmt.executeQuery("SELECT * FROM EMP");
			rs.afterLast();
			while (rs.previous()) {
				System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getDouble(3) + " " + rs.getDate(4)
						+ " " + rs.getInt(5));

			}
			rs.close();
		} catch (SQLException ex) {
			ex.printStackTrace();
		}

	}

}
