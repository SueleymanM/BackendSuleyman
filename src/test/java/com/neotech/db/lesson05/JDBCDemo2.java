package com.neotech.db.lesson05;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class JDBCDemo2 {

	public static String dbUserName = "user1";
	public static String dbPassword = "Neotech@123";

	// DB url format: jdbc:jdbctype://ipaddress:portnumber/db_name
	public static String dbUrl = "jdbc:mysql://147.182.216.34:3306/LibraryMgmt";

	public static void main(String[] args) throws SQLException {
		// Retrieve all book category names from the bookCategory table and
		// store them in an ArrayList
		// Then, print the ArrayList

		Connection conn = DriverManager.getConnection(dbUrl, dbUserName, dbPassword);

		// create a statement object
		Statement st = conn.createStatement();

		// execute the query
		ResultSet rs = st.executeQuery("Select * from bookcategory");

		List<String> categoryNames = new ArrayList<>();

		while (rs.next()) {
			categoryNames.add(rs.getObject("BookCategoryName").toString());
		}

		System.out.println(categoryNames);

		System.out.println("----------------");

		for (String category : categoryNames) {
			System.out.print(category + " ");
		}

		// close the connection and other objects
		rs.close();
		st.close();
		conn.close();
	}

}
