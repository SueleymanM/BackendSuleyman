package com.neotech.db.lesson06;

import java.util.List;
import java.util.Map;

import org.junit.Test;

import com.neotech.utils.DBUtils;

public class StoringDataUtils extends DBUtils {

	@Test
	public void getDataFromDB() {
		// create a connection first
		getConnection();

		// get the data from the database and convert it into List<Map<String, String>>
		// object
		String query = "SELECT employeeNumber, lastName, firstName, email FROM employees Limit 5";
		List<Map<String, String>> employees = storeDataFromDB(query);

		// print the results in console
		System.out.println(employees);

		// close the connections
		closeConnection();
	}

	@Test
	public void getDataFromDB2() {
		String query = "SELECT employeeNumber, lastName, firstName, email FROM employees Limit 5";
		List<Map<String, String>> employees = storeDataFromDB2(query);
		System.out.println(employees);
	}
}
