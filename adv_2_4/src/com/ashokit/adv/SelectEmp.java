package com.ashokit.adv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class SelectEmp {
	public static void main(String[] args) throws Exception {
		Class.forName("oracle.jdbc.driver.OracleDriver");
		String database_url = "jdbc:oracle:thin:@localhost:1521:orcl";
		String username = "system";
		String passaword = "tiger";
		Connection conn = DriverManager.getConnection(database_url, username, passaword);
		Statement stmt = conn.createStatement();
		String query = "SELECT * FROM EMP";
		ResultSet rs = stmt.executeQuery(query);
		while (rs.next()) {
			System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getDouble(3) + " " + rs.getDate(4) + " "
					+ rs.getInt(5));

		}
		stmt.close();
		conn.close();
	}

}
