package com.ahmed.adv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class InsertMultipleRows {
	public static void main(String[] args) {
		String databaseUrl = "jdbc:oracle:thin:@localhost:1521:orcl";
		String username = "system";
		String password = "tiger";
		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = DriverManager.getConnection(databaseUrl, username, password);
			String query = "INSERT INTO STUDENT VALUES(?,?,?)";
			pstmt = conn.prepareStatement(query);
			Scanner sc = new Scanner(System.in);
			for (int i = 1; i <= 5; i++) {
				System.out.println("Enter sudent Id:");
				int sid = sc.nextInt();
				pstmt.setInt(1, sid);

				sc.nextLine();
				System.out.println("Enter student Name:");
				String name = sc.nextLine();
				pstmt.setString(2, name);

				System.out.println("Enter student Marks:");
				int marks = sc.nextInt();
				pstmt.setInt(3, marks);
				System.out.println("Row inserted");
			}
		} catch (Exception ex) {
			ex.printStackTrace();
		} finally {
			try {
				if (pstmt != null) {
					pstmt.close();
				}
				if (conn != null) {
					conn.close();
				}
			} catch (SQLException ex) {
				System.out.println(ex.getMessage());
			}
		}
	}

}
