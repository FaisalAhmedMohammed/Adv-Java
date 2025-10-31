package adv_05; 
/* this program is used to retrive or extract the information which is stored in  result set object
 * using getx() methods */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

public class MetaData {
	public static void main(String[] args) {
		String databaseUrl = "jdbc:oracle:thin:@localhost:1521:orcl";
		String username = "system";
		String password = "tiger";
		Connection conn = null;
		Statement stmt = null;
		try {
			conn = DriverManager.getConnection(databaseUrl, username, password);
			stmt = conn.createStatement();
			String query = "SELECT * FROM EMP";
			ResultSet rs = stmt.executeQuery(query);
			ResultSetMetaData rsmd = rs.getMetaData();
			int column_count = rsmd.getColumnCount();
			for (int index = 1; index <= column_count; index++) {
				System.out.println("column number :" + index);
				System.out.println("column name :" + rsmd.getColumnName(index));
				System.out.println("column type :" + rsmd.getColumnTypeName(index));
				System.out.println("column size :" + rsmd.getColumnDisplaySize(index));
				System.out.println("isNull :" + rsmd.isNullable(index));
				System.out.println("=".repeat(50));
			}
			rs.close();

		} catch (SQLException ex) {
			ex.printStackTrace();
		} finally {
			try {
				if (stmt != null) {//here close method sqlexception we have to handle it using try
					stmt.close();//catch block 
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
