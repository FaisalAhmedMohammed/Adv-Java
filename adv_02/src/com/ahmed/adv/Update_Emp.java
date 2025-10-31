package com.ahmed.adv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Update_Emp {
	public static void main(String[] args) throws Exception {
		Class.forName("oracle.jdbc.driver.OracleDriver");
		System.out.println("Driver is loaded");
		String databaseUrl = "jdbc:oracle:thin:@localhost:1521:orcl";
		String username = "system";
		String password = "tiger";
		Connection conn = DriverManager.getConnection(databaseUrl, username, password);
		System.out.println("Connection is Established");

		Statement stmt = conn.createStatement();
		System.out.println("Statement is created");

		String query = "UPDATE EMP SET SAL=1000.0 WHERE ENAME='ASHOK'";
		int count = stmt.executeUpdate(query);
		System.out.println(count);
		System.out.println("Query is Updated");
		stmt.close();
		System.out.println("Statement is closed");
		conn.close();
		System.out.println("connection is closed");

	}

}
