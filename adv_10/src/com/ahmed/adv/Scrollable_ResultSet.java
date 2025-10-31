package com.ahmed.adv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Scrollable_ResultSet {
	public static void main(String[] args) throws Exception {
		String databaseUrl = "jdbc:oracle:thin:@localhost:1521:orcl";
		String username = "system";
		String password = "tiger";
		Connection conn = DriverManager.getConnection(databaseUrl, username, password);
		Statement stmt = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
		ResultSet rs = stmt.executeQuery("SELECT * FROM EMP");
		rs.absolute(3);// moves the cursor to after last row
		while (rs.previous()) {// printing the records from bottom to top.
			System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getDouble(3) + " " + rs.getDate(4) + " "
					+ rs.getInt(5));

		}
		System.out.println("priting the third record");
		rs.absolute(3);
		System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getDouble(3) + " " + rs.getDate(4) + " "
				+ rs.getInt(5));

		rs.close();
		stmt.close();
		conn.close();

	}

}
