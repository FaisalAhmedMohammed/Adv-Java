package com.ahmed.adv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class NewInsert {
	public static void main(String[] args) {
		String databaseUri = "jdbc:oracle:thin:@localhost:1521:orcl";
		String username = "system";
		String password = "tiger";
		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = DriverManager.getConnection(databaseUri, username, password);
			String query = "INSERT INTO STUDENT VALUES(?,?,?)";
			pstmt = conn.prepareStatement(query);
			for (int i = 1; i <= 3; i++) {
				Scanner sc = new Scanner(System.in);
				System.out.println("Enter student Id ");
				int id = sc.nextInt();
				pstmt.setInt(i, id);
				sc.nextLine();
				System.out.println("Enter student name");
				String name = sc.nextLine();
				pstmt.setString(2, name);

				System.out.println("Enter student marks");
				int marks = sc.nextInt();
				pstmt.setInt(3, marks);
				pstmt.executeUpdate();
				System.out.println("rows executed");

			}
		} catch (SQLException ex) {
			ex.printStackTrace();
		} finally {
			try {
				if (conn != null) {
					conn.close();
				}
				if (pstmt != null) {
					pstmt.close();

				}
			} catch (SQLException ee) {
				ee.printStackTrace();
			}
		}

	}
}
