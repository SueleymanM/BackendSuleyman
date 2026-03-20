package com.neotech.db.lesson06;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.junit.Test;

public class Homework {

	/*
	 * Connect to classicmodels database 
	 * Execute a query to get all information of
	 * customer with id 124
	 * Get the resultset metadata and print the number of columns
	 * Get all column names and store them in an arraylist. 
	 * Print the Arraylist
	 */

	public static String dbUserName = "user1";
	public static String dbPassword = "Neotech@123";
	public static String dbUrl = "jdbc:mysql://147.182.216.34:3306/classicmodels";

	@Test
	public void getResults() throws SQLException {
		Connection conn = DriverManager.getConnection(dbUrl, dbUserName, dbPassword);
		Statement st = conn.createStatement();
		ResultSet rs = st.executeQuery("SELECT * FROM customers WHERE customerNumber = 124");

		// MetaData of our resultset
		ResultSetMetaData rsMetaData = rs.getMetaData();

		int columnCount = rsMetaData.getColumnCount();
		System.out.println("column count: " + columnCount);

		// Create an ArrayList to keep the column names
		List<String> columnNames = new ArrayList<>();

		// loop over the resultset meta data and add each column name into columnNames
		// list
		for (int i = 1; i <= columnCount; i++) {
			columnNames.add(rsMetaData.getColumnName(i));
		}

		System.out.println(columnNames);

		// as an extra lets print the customer name and phone number
		while (rs.next()) {
			System.out.println(rs.getString("customerName") + " " + rs.getString("phone"));
		}

		// close the connections
		rs.close();
		st.close();
		conn.close();
	}
}
