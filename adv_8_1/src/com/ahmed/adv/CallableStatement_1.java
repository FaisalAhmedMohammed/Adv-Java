package com.ahmed.adv;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Types;

public class CallableStatement_1 {
	public static void main(String[] args) {
		String databaseUrl = "jdbc:mysql://localhost:3306/test";
		String uname = "root";
		String pwd = "root";
		Connection conn = null;
		CallableStatement cstmt = null;
		try {
			conn = DriverManager.getConnection(databaseUrl, uname, pwd);
			String query = "{ ? =  CALL experience_of_emplouee(?) }";
			cstmt = conn.prepareCall(query);
			cstmt.registerOutParameter(1, Types.DOUBLE);
			cstmt.setInt(2, 7369);
			cstmt.execute();

			double k = cstmt.getDouble(1);
			System.out.println("Experience of emloyee 7201 is:" + k);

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
