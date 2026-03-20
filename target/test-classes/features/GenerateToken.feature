@Token
Feature: Generate API Token

	Background:
						Given I create a token request
						And I provide the body information
						And I provide the header information
						
	Scenario:
						When I make a POST request to GenerateToken endpoint
						Then I validate the status code is 200
						And I validate that the body contains "accessToken"
						And I validate that the value of "success" is true
						