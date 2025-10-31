package com.ashokit.adv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class UpdateTheRecord {
	public static void main(String[] args) throws Exception {
		String database = "jdbc:mysql://localhost:3306/test";
		String username = "root";
		String pwd = "root";

		Connection conn = DriverManager.getConnection(database, username, pwd);
		Statement stmt = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
		String query = "select * from account";
		ResultSet rs = stmt.executeQuery(query);
		rs.next();

		rs.updateDouble(3, 7999);
		rs.updateRow();
		System.out.println("Row updated-----");
		rs.close();
		stmt.close();
		conn.close();

	}

}