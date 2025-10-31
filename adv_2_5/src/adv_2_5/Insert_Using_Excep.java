package adv_2_5;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Insert_Using_Excep {
	public static void main(String[] args) {
		String database_url = "jdbc:oracle:thin:@localhost:1521:orcl";
		String username = "system";
		String password = "tiger";
		Connection conn = null;
		Statement stmt = null;
		try {
			conn = DriverManager.getConnection(database_url, username, password);
			stmt = conn.createStatement();
			String query = "SELECT * FROM EMP";
			ResultSet rs = stmt.executeQuery(query);
			System.out.println("========Rows Inserted====");
			while (rs.next()) {
				System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getDouble(3) + " " + rs.getDate(4)
						+ rs.getInt(5));
			}
			rs.close();

		} catch (SQLException ex) {
			ex.printStackTrace();
		} finally {
			try {
				if (stmt != null) {
					stmt.close();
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
