package com.ashokit.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Insert {
	public static void main(String[] args) {
		String database = "jdbc:oracle:thin:@localhost:1521:orcl";
		String username = "system";
		String password = "tiger";
		try (Connection conn = DriverManager.getConnection(database, username, password);
				Statement stmt = conn.createStatement()) {
			String quer = "INSERT INTO EMP VALUES(111,'SCOTT',5000.0,'01-JAN-2001',60)";
			stmt.executeUpdate(quer);
			System.out.println("Row Executed");

		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}

}
