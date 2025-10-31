package com.ashokit.adv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class BatchProcesssing {
	public static void main(String[] args) {
		String databaserl = "jdbc:oracle:thin:@localhost:1521:orcl";
		String username = "system";
		String password = "tiger";
		try (Connection conn = DriverManager.getConnection(databaserl, username, password);
				Statement stmt = conn.createStatement()) {
			stmt.addBatch("INSERT INTO EMP VALUES(123,'ALEX',3000,'10-SEP-2004',20)");
			stmt.addBatch("UPDATE EMP SET SAL=10000 WHERE ENAME ='FAISAL'");
			stmt.addBatch("DELETE FROM EMP WHERE EMPNO=771");
			int x[] =stmt.executeBatch();
			System.out.println("Execution completed");

		} catch (SQLException ex) {
			ex.printStackTrace();
		}
	}

}
