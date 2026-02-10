package com.selenium.DMLOperations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ConcatCommand {
	public static void main(String[] arg) throws SQLException {
		Connection conn = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/seleniumtestdata", "root", "root");

		  Statement stmt = conn.createStatement();
		  
		    System.out.println("==== Query 1 ====");
	        ResultSet rs1 = stmt.executeQuery("SELECT CONCAT(ename, job) AS name_job FROM emp WHERE deptno = 10");
	        while (rs1.next()) {
	            System.out.println(rs1.getString("name_job"));
	        }
	        
	        System.out.println(" ");
	        System.out.println("==== Query 2 ====");
	        ResultSet rs2 = stmt.executeQuery("SELECT CONCAT(ename, job) AS name_job FROM emp WHERE deptno = 20");
	        while (rs2.next()) {
	            System.out.println(rs2.getString("name_job"));
	        }
	        
	        System.out.println(" ");
	        System.out.println("==== Query 3 ====");
	        ResultSet rs3 = stmt.executeQuery("SELECT CONCAT(ename, job) AS name_job FROM emp WHERE deptno = 30");
	        while (rs3.next()) {
	            System.out.println(rs3.getString("name_job"));
	        }
	 
	        conn.close();
	    }
}
