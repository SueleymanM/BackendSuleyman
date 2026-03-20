package com.neotech.api.lesson05;

import org.hamcrest.Matchers;
import org.json.JSONObject;
import org.junit.Test;

import com.neotech.utils.APIConstants;
import com.neotech.utils.APIGlobalVariables;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class POST_CreateStudent {

	@Test
	public void createStudent() {
		RestAssured.baseURI = APIConstants.BASE_URI;

		String payload = "{\r\n" + " " + " "
				+ "\"firstName\": \"" + APIGlobalVariables.firstName + "\",\r\n"
				+ "\"lastName\":  \"" + APIGlobalVariables.lastName + "\",\r\n" + "  "
				+ "\"email\": \"" + APIGlobalVariables.email + "\",\r\n" + "  "
				+ "\"city\": \"" + APIGlobalVariables.city + "\",\r\n"
				+ "\"state\": \"" + APIGlobalVariables.state + "\",\r\n" + "  "
				+ "\"studentNumber\": \"" + APIGlobalVariables.studentNumber + "\"\r\n" + "}";

		/////////////////////////////////////////////////////////////////////////////////////
		String payload2 = """
				 {
				  “firstName”: “APIGlobalVariables.firstName”,
				  “lastName”: “APIGlobalVariables.lastName”,
				  “email”: “APIGlobalVariables.email”,
				  “city”: “APIGlobalVariables.city”,
				  “state”: “APIGlobalVariables.state”,
				  “studentNumber”: “APIGlobalVariables.studentNumber”
				                     }
				""";

		/////////////////////////////////////////////////////////////////////////////////77
		JSONObject jsonObject = new JSONObject();
		jsonObject.put("firstName", APIGlobalVariables.firstName);
		jsonObject.put("lastName", APIGlobalVariables.lastName);
		jsonObject.put("email", APIGlobalVariables.email);
		jsonObject.put("city", APIGlobalVariables.city);
		jsonObject.put("state", APIGlobalVariables.state);
		jsonObject.put("studentNumber", APIGlobalVariables.studentNumber);

		String payload3 = jsonObject.toString();
		
		/////////////////////////////////////////////////////////////////////////////7
		String payload4 = String.format(
			    """
			    {
			      "firstName": "%s",
			      "lastName": "%s",
			      "email": "%s",
			      "city": "%s",
			      "state": "%s",
			      "studentNumber": "%s"
			    }
			    """,
			    APIGlobalVariables.firstName,
			    APIGlobalVariables.lastName,
			    APIGlobalVariables.email,
			    APIGlobalVariables.city,
			    APIGlobalVariables.state,
			    APIGlobalVariables.studentNumber
			);

		System.out.println(payload);

		RestAssured.given().auth().oauth2(APIGlobalVariables.token).body(payload).contentType(ContentType.JSON).when()
				.post(APIConstants.CREATE_STUDENT_ENDPOINT).prettyPeek().then().assertThat().statusCode(200).and()
				.body("result.firstName", Matchers.equalTo(APIGlobalVariables.firstName)).and()
				.body("result.email", Matchers.equalTo(APIGlobalVariables.email));

	}
}
