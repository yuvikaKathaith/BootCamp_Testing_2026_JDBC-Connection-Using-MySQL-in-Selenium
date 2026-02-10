package com.selenium.DMLOperations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DistinctClauseDemo {
	static final String DB_URL = "jdbc:mysql://127.0.0.1:3306/seleniumtestdata";
	static final String USER = "root";
	static final String PASS = "root";
	static final String QUERY = "select distinct(job) from emp";

	public static void main(String[] args) {
		// Open a Connection
		try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
				Statement stmt = conn.createStatement();
				ResultSet rs = stmt.executeQuery(QUERY);) {
			while (rs.next()) {
				System.out.println("Job: " + rs.getString("job"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
