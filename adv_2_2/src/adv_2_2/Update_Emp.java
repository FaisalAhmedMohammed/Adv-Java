package adv_2_2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Update_Emp {
	public static void main(String[] args) throws Exception {
		Class.forName("oracle.jdbc.driver.OracleDriver");
		System.out.println("Driver is loaded");
		String database_url = "jdbc:oracle:thin:@localhost:1521:orcl";
		String username = "system";
		String password = "tiger";
		Connection conn = DriverManager.getConnection(database_url, username, password);
		System.out.println("Connection is Established");
		Statement stmt = conn.createStatement();
		System.out.println("Statement is created");
		String query = "UPDATE EMP SET SAL =7000.0 WHERE ENAME='NISHA'";
		int count = stmt.executeUpdate(query);
		System.out.println("Query is executed");
		System.out.println(count + " rows effected");
		System.out.println("process the result");
		stmt.close();
		System.out.println("close the statement ");
		conn.close();
		System.out.println("close the connection");

	}

}
