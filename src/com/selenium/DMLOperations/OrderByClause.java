package com.selenium.DMLOperations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class OrderByClause {
	static final String DB_URL = "jdbc:mysql://127.0.0.1:3306/seleniumtestdata";
	static final String USER = "root";
	static final String PASS = "root";

	public static void main(String[] args) {
		try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
				Statement stmt = conn.createStatement()) {

			// 1) EMPNO
			System.out.println("\n--- ORDER BY EMPNO ---");
			ResultSet rs1 = stmt.executeQuery("select * from emp order by empno");
			while (rs1.next()) {
				System.out.println(rs1.getInt("empno") + "  " + rs1.getString("ename") + " " + rs1.getString("job")
						+ " " + rs1.getString("mgr") + " " + rs1.getString("hiredate") + " " + rs1.getString("sal")
						+ " " + rs1.getString("comm") + " " + rs1.getString("deptno"));
			}

			// 2) ENAME
			System.out.println("\n--- ORDER BY ENAME ---");
			ResultSet rs2 = stmt.executeQuery("select * from emp order by ename");
			while (rs2.next()) {
				System.out.println(rs2.getInt("empno") + "  " + rs2.getString("ename") + " " + rs2.getString("job")
				+ " " + rs2.getString("mgr") + " " + rs2.getString("hiredate") + " " + rs2.getString("sal")
				+ " " + rs2.getString("comm") + " " + rs2.getString("deptno"));
			}

			// 3) JOB
			System.out.println("\n--- ORDER BY JOB ---");
			ResultSet rs3 = stmt.executeQuery("select * from emp order by job");
			while (rs3.next()) {
				System.out.println(rs3.getInt("empno") + "  " + rs3.getString("ename") + " " + rs3.getString("job")
				+ " " + rs3.getString("mgr") + " " + rs3.getString("hiredate") + " " + rs3.getString("sal")
				+ " " + rs3.getString("comm") + " " + rs3.getString("deptno"));
			}

			// 4) MGR
			System.out.println("\n--- ORDER BY MGR ---");
			ResultSet rs4 = stmt.executeQuery("select * from emp order by mgr");
			while (rs4.next()) {
				System.out.println(rs4.getInt("empno") + "  " + rs4.getString("ename") + " " + rs4.getString("job")
				+ " " + rs4.getString("mgr") + " " + rs4.getString("hiredate") + " " + rs4.getString("sal")
				+ " " + rs4.getString("comm") + " " + rs4.getString("deptno"));
			}

			// 5) HIREDATE
			System.out.println("\n--- ORDER BY HIREDATE ---");
			ResultSet rs5 = stmt.executeQuery("select * from emp order by hiredate");
			while (rs5.next()) {
				System.out.println(rs5.getInt("empno") + "  " + rs5.getString("ename") + " " + rs5.getString("job")
				+ " " + rs5.getString("mgr") + " " + rs5.getString("hiredate") + " " + rs5.getString("sal")
				+ " " + rs5.getString("comm") + " " + rs5.getString("deptno"));
			}

			// 6) SAL
			System.out.println("\n--- ORDER BY SAL ---");
			ResultSet rs6 = stmt.executeQuery("select * from emp order by sal");
			while (rs6.next()) {
				System.out.println(rs6.getInt("empno") + "  " + rs6.getString("ename") + " " + rs6.getString("job")
				+ " " + rs6.getString("mgr") + " " + rs6.getString("hiredate") + " " + rs6.getString("sal")
				+ " " + rs6.getString("comm") + " " + rs6.getString("deptno"));
			}

			// 7) COMM
			System.out.println("\n--- ORDER BY COMM ---");
			ResultSet rs7 = stmt.executeQuery("select * from emp order by comm");
			while (rs7.next()) {
				System.out.println(rs7.getInt("empno") + "  " + rs7.getString("ename") + " " + rs7.getString("job")
				+ " " + rs7.getString("mgr") + " " + rs7.getString("hiredate") + " " + rs7.getString("sal")
				+ " " + rs7.getString("comm") + " " + rs7.getString("deptno"));
			}

			// 8) DEPTNO
			System.out.println("\n--- ORDER BY DEPTNO ---");
			ResultSet rs8 = stmt.executeQuery("select * from emp order by deptno");
			while (rs8.next()) {
				System.out.println(rs8.getInt("empno") + "  " + rs8.getString("ename") + " " + rs8.getString("job")
				+ " " + rs8.getString("mgr") + " " + rs8.getString("hiredate") + " " + rs8.getString("sal")
				+ " " + rs8.getString("comm") + " " + rs8.getString("deptno"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
