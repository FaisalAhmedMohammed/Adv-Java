package com.ashokit.adv;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import javax.sql.DataSource;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
/*when we are working with hikari cp first we have to create hikaricofig object and 
 * hikariDatasouece object and pass the config object in it*/
public class NewConnectionPool {
	public static void main(String[] args) {
		DataSource datasource = nitializeDataSource();
		Connection conn = null;
		Statement stmt = null;
		try {
			conn = datasource.getConnection();
			stmt = conn.createStatement();
			String quert = "INSERT INTO ACCOUNT VALUES(40040011,'SATISH',3000)";
			stmt.executeUpdate(quert);
			System.out.println("row inserted");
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
			} catch (SQLException ee) {
				ee.printStackTrace();
			}
		}

	}

	private static DataSource nitializeDataSource() {
		HikariConfig config = new HikariConfig();
		config.setJdbcUrl("jdbc:mysql://localhost:3306/test");
		config.setUsername("root");
		config.setPassword("root");
		config.setMaximumPoolSize(10);//How many connection data source can create in pool

		HikariDataSource datasource = new HikariDataSource(config);
		return datasource;
	}

}
