package adv_2_6;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

public class ResultSetMetaDataNew {
	public static void main(String[] args) {
		String database_Url = "jdbc:oracle:thin:@localhost:1521:orcl";
		String username = "system";
		String password = "tiger";
		Connection conn = null;
		Statement stmt = null;
		try {
			conn = DriverManager.getConnection(database_Url, username, password);
			stmt = conn.createStatement();
			String query = "SELECT * FROM EMP";
			ResultSet rs = stmt.executeQuery(query);
			ResultSetMetaData rsmd = rs.getMetaData();
			int Column_count = rsmd.getColumnCount();
			for (int index = 1; index < Column_count; index++) {
				System.out.println("Column Name :" + rsmd.getColumnName(index));
				System.out.println("Column Type :" + rsmd.getColumnTypeName(index));
				System.out.println("Column Size :" + rsmd.getColumnDisplaySize(index));
				System.out.println("Is Nullable :" + rsmd.isNullable(index));
				System.out.println("===================================");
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