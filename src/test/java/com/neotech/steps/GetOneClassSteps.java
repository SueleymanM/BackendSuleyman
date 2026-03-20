package com.neotech.steps;

import org.hamcrest.Matchers;

import com.neotech.utils.APIConstants;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class GetOneClassSteps {

	RequestSpecification request;
	Response response;

	@Given("I create a request")
	public void i_create_a_request() {
		RestAssured.baseURI = APIConstants.BASE_URI;
		request = RestAssured.given();
	}

	@Given("I provide the ClassId {int} as the path parameter")
	public void i_provide_the_class_id_as_the_path_parameter(Integer ClassId) {
		request.pathParam("Id", ClassId);
	}

	@When("I make a GET request to the GetOneClass endpoint")
	public void i_make_a_get_request_to_the_get_one_class_endpoint() {
		response = request.when().get(APIConstants.GET_ONE_CLASS_ENDPOINT);
		response.prettyPeek();
	}

	@Then("I validate that the status code is {int}")
	public void i_validate_that_the_status_code_is(Integer statusCode) {
		response.then().assertThat().statusCode(statusCode);
	}

	@Then("I validate that the Id in the response body is {int}")
	public void i_validate_that_the_id_in_the_response_body_is(Integer id) {
		response.then().assertThat().body("result.id", Matchers.equalTo(id));
	}

	@Then("I valiate that the class term is {string}")
	public void i_valiate_that_the_class_term_is(String term) {
		response.then().assertThat().body("result.term", Matchers.equalTo(term));
	}
}
