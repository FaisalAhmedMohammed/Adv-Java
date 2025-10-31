package adv_2_7;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Prepared_Statement {
	public static void main(String[] args) {
		String database_url = "jdbc:oracle:thin:@localhost:1521:orcl";
		String username = "system";
		String password = "tiger";
		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = DriverManager.getConnection(database_url, username, password);
			String query = "INSERT INTO STUDENT VALUES(?,?,?)";
			pstmt = conn.prepareStatement(query);
			Scanner sc = new Scanner(System.in);
			for (int i = 1; i <= 5; i++) {
				System.out.println("Enter student id");
				int id = sc.nextInt();
				// setting the
				pstmt.setInt(1, id);
				sc.nextLine();
				System.out.println("Enter student name");
				String names = sc.nextLine();
				pstmt.setString(2, names);
				System.out.println("Enter student marks");
				int marks = sc.nextInt();
				pstmt.setInt(3, marks);
				// Execute the query
				int count = pstmt.executeUpdate();
				System.out.println("rows inseted");
			}
		} catch (SQLException ex) {
			ex.printStackTrace();
		} finally {
			try {
				if (pstmt != null) {
					pstmt.close();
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
