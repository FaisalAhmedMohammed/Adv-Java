package com.ashokit.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Delete {
	public static void main(String[] args) {
		String database = "jdbc:oracle:thin:@localhost:1521:orcl";
		String username = "system";
		String password = "tiger";
		try (Connection conn = DriverManager.getConnection(database, username, password);
				Statement stmt = conn.createStatement()) {
			String query = "DELETE FROM EMP WHERE ENAME='SCOTT'";
			stmt.executeUpdate(query);
			System.out.println("Row Deleted");

		} catch (Exception ex) {
			ex.printStackTrace();
		}

	}

}
