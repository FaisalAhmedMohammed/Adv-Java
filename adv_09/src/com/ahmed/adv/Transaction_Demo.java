package com.ahmed.adv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Transaction_Demo {
	public static void main(String[] args) {
		String db = "jdbc:mysql://localhost:3306/test";
		String user = "root";
		String pwd = "root";
		Connection conn = null;
		try {
			conn = DriverManager.getConnection(db, user, pwd);
			conn.setAutoCommit(false);// transaction begin
			int fromAccount = 10011011;
			int toAccount = 20022022;
			double amount = 1000;
			boolean flag = transferfunds(conn, fromAccount, toAccount, amount);
			if (flag == false) {
				throw new Exception();
			} else {
				conn.commit();
				System.out.println("Transaction success||money Transfered");
			}

		} catch (Exception ex) {
			try {
				if (conn != null) {
					conn.rollback();
					System.out.println("Transaction failed||money not Transfered");
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}

		} finally {
			try {
				if (conn != null) {
					conn.close();
				}
			} catch (SQLException eee) {
				eee.printStackTrace();
			}
		}
	}

	private static boolean transferfunds(Connection conn, int fromAccount, int toAccount, double amount)
			throws Exception {
		try {
			Statement stmt = conn.createStatement();
			ResultSet rs1 = stmt
					.executeQuery("SELECT ACCOUNT_BALANCE FROM ACCOUNT1 WHERE ACCOUNT_NUMBER =" + fromAccount);
			rs1.next();
			double bal_fromAccount = rs1.getDouble("ACCOUNT_BALANCE");

			ResultSet rs2 = stmt.executeQuery("SELECT ACCOUNT_BALANCE FROM ACCOUNT1 WHERE ACCOUNT_NUMBER=" + toAccount);
			rs2.next();
			double bal_toAccount = rs2.getDouble("ACCOUNT_BALANCE");
			stmt.close();
			stmt.executeUpdate("UPDATE ACCOUNT1 SET AMOUNT_BALANCE=" + (bal_fromAccount - amount)
					+ "where ACCOUNT_NUMBER" + fromAccount);
			stmt.executeUpdate("UPDATE ACCOUNT1 SET AMOUNT_BALANCE=" + (bal_toAccount + amount)
					+ "where ACCOUNT_NUMBER=" + toAccount);

			stmt.close();
			if (bal_fromAccount - amount < 0) {
				return false;
			} else {
				return true;
			}
		} finally {

		}

	}

}
