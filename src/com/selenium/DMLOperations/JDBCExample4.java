package com.selenium.DMLOperations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JDBCExample4 {
	static final String DB_URL = "jdbc:mysql://127.0.0.1:3306/seleniumtestdata";
	static final String USER = "root";
	static final String PASS = "root";
	static final String QUERY = "select order_id, order_date, order_mode, customer_id, order_total from order_new";

	public static void main(String[] args) {
		// Open a Connection
		try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
				Statement stmt = conn.createStatement();
				ResultSet rs = stmt.executeQuery(QUERY);) {
			while (rs.next()) {
				System.out.println("OrderID: " + rs.getString("order_id"));
				System.out.println("Date of Order: " + rs.getString("order_date"));
				System.out.println("Mode of Order: " + rs.getString("order_mode"));
				System.out.println("Customer ID : " + rs.getString("customer_id"));
				System.out.println("Total Order : " + rs.getString("order_total"));
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
	}
}
