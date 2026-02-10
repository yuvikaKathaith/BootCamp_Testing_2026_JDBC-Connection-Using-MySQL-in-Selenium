package com.selenium.DMLOperations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JDBCExample3 {
	static final String DB_URL = "jdbc:mysql://127.0.0.1:3306/seleniumtestdata";
	static final String USER = "root";
	static final String PASS = "root";
	static final String QUERY = "select customer_id, cust_last_name, date_of_birth, account_mgr_id from cust_new";

	public static void main(String[] args) {
		// Open a Connection
		try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
				Statement stmt = conn.createStatement();
				ResultSet rs = stmt.executeQuery(QUERY);) {
			while (rs.next()) {
				System.out.println("CustomerID: " + rs.getString("customer_id"));
				System.out.println("Name: " + rs.getString("cust_last_name"));
				System.out.println("DOB: " + rs.getString("date_of_birth"));
				System.out.println("Account Manager ID : " + rs.getString("account_mgr_id"));
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
	}
}
