package com.ahmed.adv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Delete_Emp {
	public static void main(String[] args) throws Exception {
		Class.forName("oracle.jdbc.driver.OracleDriver");
		System.out.println("Driver is loaded");
		String database_url = "jdbc:oracle:thin:@localhost:1521:orcl";
		String username = "system";
		String password = "tiger";
		Connection conn = DriverManager.getConnection(database_url, username, password);
		System.out.println("Connection is Established");
		Statement stmt = conn.createStatement();
		System.out.println("Statement is Created");
		String query = "DELETE FROM EMP WHERE ENAME='NISHA'";
		int count = stmt.executeUpdate(query);
		System.out.println("Query is created");
		System.out.println("rows Effected:" + count);
		System.out.println("Process the result");
		stmt.close();
		System.out.println("Statement is closed");
		conn.close();
		System.out.println("Connectio is closed");
	}

}
