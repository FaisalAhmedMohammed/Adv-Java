package com.ahmed.adv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Delect_Emp {
	public static void main(String[] args) throws Exception {
		Class.forName("oracle.jdbc.driver.OracleDriver");
		System.out.println("Driver is loaded");
		String databaseUrl = "jdbc:oracle:thin:@localhost:1521:orcl";
		String username = "system";
		String password = "tiger";
		Connection conn = DriverManager.getConnection(databaseUrl, username, password);
		System.out.println("Connection is Establish");
		Statement stmt = conn.createStatement();
		System.out.println("Statement is created");
		String query = "DELETE FROM EMP WHERE ENAME='ASHOK'";
		int count = stmt.executeUpdate(query);
		System.out.println("Recored Effected"+count);
		System.out.println("Query is executed");
		stmt.close();
		System.err.println("Statement is closed");
		conn.close();
		System.out.println("Connection is closed");

	}

}
