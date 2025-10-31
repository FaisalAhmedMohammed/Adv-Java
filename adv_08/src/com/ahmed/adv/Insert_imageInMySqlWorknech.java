package com.ahmed.adv;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Insert_imageInMySqlWorknech {
	public static void main(String[] args) {
		String databaseUrl = "jdbc:mysql://localhost:3306/test";
		String username = "root";
		String password = "root";
		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			String query = "INSERT INTO IMAGES VALUES(?,?)";
			conn = DriverManager.getConnection(databaseUrl, username, password);
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, "earth");

			File file = new File("C:\\Users\\admin\\OneDrive\\planet.png");
			FileInputStream fis = new FileInputStream(file);

			pstmt.setBinaryStream(2, fis);
			pstmt.executeUpdate();
			System.out.println("Row Inserted");
		} catch (SQLException | IOException ex) {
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
				ex.printStackTrace();
			}
		}

	}

}
