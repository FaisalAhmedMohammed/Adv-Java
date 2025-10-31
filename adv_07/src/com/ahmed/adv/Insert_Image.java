package com.ahmed.adv;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

class Insert_Image {
	public static void main(String[] args) {
		String databaseUrl = "jdbc:oracle:thin:@localhost:1521:orcl";
		String username = "system";
		String password = "tiger";
		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = DriverManager.getConnection(databaseUrl, username, password);
			String query = "INSERT INTO IMAGES VALUES(?,?)";
			pstmt = conn.prepareStatement(query);
			// Here setting the parameters
			pstmt.setString(1, "earth");
			/*
			 * whenever we want to read the data from the file whether it is a text or image
			 * we have to create FileInputStream object and pass the image path
			 */
			File file = new File("C:\\Users\\admin\\OneDrive\\earth.png");
			FileInputStream fis = new FileInputStream(file);

			// them we have to call SetBinaryStream method.

			pstmt.setBinaryStream(2, fis,(int) fis.available());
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
