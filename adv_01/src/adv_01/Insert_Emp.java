package adv_01;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Insert_Emp {
	public static void main(String[] args) throws Exception {
		Class.forName("oracle.jdbc.driver.OracleDriver");
		System.out.println("Driver is loaded");

		String databaseUrl = "jdbc:oracle:thin:@localhost:1521:orcl";
		String username = "system";
		String password = "tiger";
		Connection conn = DriverManager.getConnection(databaseUrl, username, password);
		System.out.println("Connection is established ");
		Statement stmt = conn.createStatement();
		System.out.println("Statement is created");

		String query = " INSERT INTO EMP VALUES(32,'ASHOK',0000.0,'12-JUN-09',9)";
		int count = stmt.executeUpdate(query);
		System.out.println("query is executed");
		stmt.close();
		System.out.println("statemtent is closed");
		conn.close();
		System.out.println("connection is closed");

	}

}
