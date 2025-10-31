package adv_2_1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class InsertInToTable {
	public static void main(String[] args) throws Exception {
		Class.forName("oracle.jdbc.driver.OracleDriver");
		System.out.println("Driver is loaded");
		String database_url = "jdbc:oracle:thin:@localhost:1521:orcl";
		String username = "system";
		String password = "tiger";
		Connection conn = DriverManager.getConnection(database_url, username, password);
		System.out.println("connection is Established");
		Statement stmt = conn.createStatement();
		System.out.println("Statement is Created");
		String query = "INSERT INTO EMP VALUES(1,'NISHA',1000.0,'14-FEB-1989',30)";
		int count = stmt.executeUpdate(query);
		System.out.println("Execute the query");
		System.out.println("rows inserted=" + count);
		System.out.println("Process the result");
		stmt.close();
		System.out.println("Close the statement");
		conn.close();
		System.out.println("Close the connection");

	}

}
