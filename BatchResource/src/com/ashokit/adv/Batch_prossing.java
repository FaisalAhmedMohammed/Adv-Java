package com.ashokit.adv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Batch_prossing {
	public static void main(String[] args) {
		String database = "jdbc:oracle:thin:@localhost:1521:orcl";
		String username = "system";
		String password = "tiger";
		try (Connection conn = DriverManager.getConnection(database, username, password);
				Statement stmt = conn.createStatement()) {
			stmt.addBatch("INSERT INTO EMP VALUES(111,'SCOTT',2000.0,'01-JAN-1985',20)");
			stmt.addBatch("UPDATE EMP SET SAL=200 WHERE ENAME='ALEX'");
			stmt.addBatch("DELETE FROM DEPT WHERE DNAME='SELES'");
			int[] a = stmt.executeBatch();
			System.out.println("Row executed");
		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}

}
