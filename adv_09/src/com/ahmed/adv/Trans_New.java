package com.ahmed.adv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Trans_New {
	public static void main(String[] args) {
		String db = "jdbc:mysql://localhost:3306/test";
		String user = "root";
		String pwd = "root";
		Connection conn = null;
		try {
			conn = DriverManager.getConnection(db, user, pwd);
			conn.setAutoCommit(false);//here transaction begin
			//first we need to take the variables from which account to which account u need to transfer funds.
			int fromAccount = 10011011;
			int toAccount = 20022022;
			double amount = 3500;
			boolean flag = transferfunds(conn, fromAccount, toAccount, amount);// negative balance is not allowed then
																				// throw exception
			if (flag == false) {
				throw new Exception();

			} else {
				conn.commit();
				System.out.println("Transaction successful  !! money Transfered");
			}

		} catch (Exception e) {
			try {
				if (conn != null) {
					conn.rollback();
					System.out.println("Transaction failed  !! money not Transfered");
				}

			} catch (SQLException ex) {
				ex.printStackTrace();
			}
		} finally {
			try {
				if (conn != null) {
					conn.close();
				}
			} catch (SQLException ee) {
				ee.printStackTrace();
			}

		}

	}

	private static boolean transferfunds(Connection conn, int fromAccount, int toAccount, double amount)
			throws Exception {
		try {
			Statement stmt = conn
					.createStatement();/* here we are fetching the data from result set object then updating it */
			ResultSet rs1 = stmt.executeQuery("SELECT ACCOUNT_BALANCE FROM ACCOUNT WHERE ACCOUNT_NUMBER +"
					+ fromAccount);/* it selects amount of fromaccount */
			rs1.next();
			double bal_fromAccount = rs1.getDouble("ACCOUNT_BALANCE");
			rs1.close();

			// here we are fething toAccount Balance
			ResultSet rs2 = stmt.executeQuery("SELECT ACCOUNT_BALANCE FROM ACCOUNT WHERE ACCOUNT_NUMBER +" + toAccount);
			rs2.next();
			double bal_toAccount = rs2.getDouble("ACCOUNT_BALANCE");
			rs2.close();
			// now we are updating the balance in the table
			stmt.executeUpdate("UPDATE ACCOUNT SET ACCOUNT_BALANCE" + (bal_fromAccount - amount)
					+ "WHERE ACCOUNT_NUMBER " + fromAccount);
			stmt.executeUpdate("UPDATE ACCOUNT SET ACCOUNT_BALANCE" + (bal_toAccount + amount) + "WHERE ACCOUNT_NUMBER"
					+ toAccount);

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
