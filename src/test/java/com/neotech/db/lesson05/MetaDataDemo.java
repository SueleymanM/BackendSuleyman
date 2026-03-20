package com.neotech.db.lesson05;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

import org.junit.Test;



public class MetaDataDemo {

	public static String dbUserName = "user1";
	public static String dbPassword = "Neotech@123";

	// DB url format: jdbc:jdbctype://ipaddress:portnumber/db_name
	public static String dbUrl = "jdbc:mysql://147.182.216.34:3306/classicmodels";

	@Test
	public void dbMetaData() throws SQLException {
		Connection conn = DriverManager.getConnection(dbUrl, dbUserName, dbPassword);

		// Database MetaData: information about the database itself
		DatabaseMetaData dbMetaData = conn.getMetaData();

		String driverName = dbMetaData.getDriverName();
		System.out.println(driverName);

		String dbVersion = dbMetaData.getDatabaseProductVersion();
		System.out.println(dbVersion);

		String dbName = dbMetaData.getDatabaseProductName();
		System.out.println(dbName);

		conn.close();
	}

	@Test
	public void rsMetaData() throws SQLException {
		Connection conn = DriverManager.getConnection(dbUrl, dbUserName, dbPassword);

		// create a statement object
		Statement st = conn.createStatement();

		// execute the query
		ResultSet rs = st.executeQuery("SELECT * FROM employees WHERE employeeNumber < 1111");

		// now we have a ResultSet. I can look into its MetaData
		// ResultSet MetaData: Information about the resultset
		ResultSetMetaData rsMetaData = rs.getMetaData();

		// what can i get from the rsMetaData?

		// I can get the total number of columns:
		int columnCount = rsMetaData.getColumnCount();
		System.out.println("column count: " + columnCount);

		// get the name of the first column
		String columnName1 = rsMetaData.getColumnName(1);
		System.out.println("column 1 is: " + columnName1);

		// get the name of the third column
		String columnName3 = rsMetaData.getColumnName(3);
		System.out.println("column 3 is: " + columnName3);

		System.out.println("printing all the column types");

		for (int i = 1; i <= columnCount; i++) {
			String columnType = rsMetaData.getColumnTypeName(i);
			System.out.println("type for column " + i + " --> " + columnType);
		}
		
		System.out.println("printing all the column names");
		
		for (int i = 1; i <= columnCount; i++) {
			String columnType = rsMetaData.getColumnName(i);
			System.out.println("type for column " + i + " --> " + columnType);
		}

		rs.close();
		st.close();
		conn.close();
	}
}
