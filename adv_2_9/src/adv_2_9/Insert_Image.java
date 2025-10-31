package adv_2_9;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Insert_Image {
	public static void main(String[] args) {
		String databse_url = "jdbc:oracle:thin:@localhost:1521:orcl";
		String username = "system";
		String password = "tiger";
		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = DriverManager.getConnection(databse_url, username, password);
			String query = "INSERT INTO IMAGES VALUES(?,?)";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, "earth");
			FileInputStream fls = new FileInputStream("C:\\images\\earth.jpg");
			pstmt.setBinaryStream(2, fls);
			int result = pstmt.executeUpdate();
			if (result == 0) {
				System.out.println("image not inserted");
			} else {
				System.out.println("image inserted");
			}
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
			} catch (SQLException ee) {
				ee.printStackTrace();
			}
		}

	}
}