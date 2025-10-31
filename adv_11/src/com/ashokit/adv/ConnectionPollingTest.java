package com.ashokit.adv;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import javax.sql.DataSource;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class ConnectionPollingTest {
	public static void main(String[] args) {
		DataSource dataSource = initializeDataSource();
		Connection conn = null;
		Statement stmt = null;
		try {
			conn = dataSource.getConnection();// HERE CONNECTION IS OBJAINED FROM POOL
			stmt = conn.createStatement();
			stmt.executeUpdate("INSERT INTO ACCOUNT VALUES(33003022,'FAISAL',2100)");
			System.out.println("row inseted");
		} catch (SQLException ex) {
			ex.printStackTrace();
		} finally {
			try {
				if (conn != null) {
					conn.close();
				}
				if (stmt != null) {
					stmt.close();
				}
			} catch (SQLException ee) {
				ee.printStackTrace();
			}
		}

	}

	private static DataSource initializeDataSource() {
		HikariConfig config = new HikariConfig();
		config.setJdbcUrl("jdbc:mysql://localhost:3306/test");
		config.setUsername("root");
		config.setPassword("root");
		config.setMaximumPoolSize(10);

		HikariDataSource dataSource = new HikariDataSource(config);

		return dataSource;
	}

}
