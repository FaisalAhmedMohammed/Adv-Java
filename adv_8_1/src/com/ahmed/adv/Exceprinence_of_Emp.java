package com.ahmed.adv;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Types;

public class Exceprinence_of_Emp {
	public static void main(String[] args) {
		String database = "jdbc:mysql://localhost:3306/test";
		String username = "root";
		String pwd = "root";
		Connection conn = null;
		CallableStatement cstmt = null;
		try {
			conn = DriverManager.getConnection(database, username, pwd);
			String query = "{? = CALL experience_of_emplouee(?)}";
			cstmt = conn.prepareCall(query);
			cstmt.registerOutParameter(1, Types.DOUBLE);
			cstmt.setInt(2, 7209);
			cstmt.execute();
			double f = cstmt.getDouble(1);
			System.out.println(f);
		} catch (SQLException ex) {
			ex.printStackTrace();
		} finally {
			try {
				if (cstmt != null) {
					cstmt.close();
				}
				if (conn != null) {
					conn.close();
				}
			} catch (SQLException ex) {
				ex.printStackTrace();
			}
		}
	}
}
