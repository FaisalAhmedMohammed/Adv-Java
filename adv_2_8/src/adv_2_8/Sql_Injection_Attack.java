package adv_2_8;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Sql_Injection_Attack {
	public static void main(String[] args) {
		String database_url = "oracle:jdbc:thin:@localhost:1521:orcl";
		String username = "system";
		String password = "tiger";
		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = DriverManager.getConnection(database_url, username, password);
			String query = "SELECT * FROM USERS WHERE USERNAME=?";
			pstmt = conn.prepareStatement(query);
			ResultSet rs = pstmt.executeQuery();
			pstmt.setString(1, query);
			while (rs.next()) {
				System.out.println("User ID: " + rs.getInt("ID"));
				System.out.println("Username: " + rs.getString("USERNAME"));
				System.out.println("Email: " + rs.getString("EMAIL"));

			}

		} catch (SQLException ex) {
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
