package com.selenium.DMLOperations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class MySQLDMLCommands {

	public static void main(String[] arg) throws SQLException {
		Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/automationtesting", "root", "root");

		Statement start = con.createStatement();
	
		String s1 = "INSERT INTO contacts (firstname, lastname, emailid, mobilenumber, company)"
				+ "VALUES ('Happy', 'Singh', 'happy.singh@yahoo.com', '+919121314152', 'Transport');";
		String s2 = "INSERT INTO contacts (firstname, lastname, emailid, mobilenumber, company)"
				+ "VALUES ('Harry', 'Potter', 'harry.potter@example.com', '+919121314221', 'Logitech');";
		String s3 = "INSERT INTO contacts (firstname, lastname, emailid, mobilenumber, company)"
				+ "VALUES ('Nick', 'Paaji', 'nick.paaji@yahoo.com', '+919111314151', 'Yahoo');";
		String s4 = "INSERT INTO contacts (firstname, lastname, emailid, mobilenumber, company)"
				+ "VALUES ('Holland', 'Barret', 'holland.barret@googlr.com', '+919121114151', 'H&B');";
		String s5 = "INSERT INTO contacts (firstname, lastname, emailid, mobilenumber, company)"
				+ "VALUES ('Yin', 'Kin', 'yin.kin@yahoo.com', '+919121311151', 'Apple');";
		String s6 = "INSERT INTO contacts (firstname, lastname, emailid, mobilenumber, company)"
				+ "VALUES ('Carry', 'Minati', 'carry.paaji@yahoo.com', '+919121314151', 'Yahoo');";
		start.execute(s1);
		start.execute(s2);
		start.execute(s3);
		start.execute(s4);
		start.execute(s5);
		start.execute(s6);

		con.close();
		System.out.println("Statment Executed: Inserted value successfully!");
	}
}
