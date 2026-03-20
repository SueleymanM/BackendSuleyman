@OneClass
Feature: Get one Class API
						This feature will be used to fetch one class using the endpoint in api doc
					
				Background:
								Given I create a request
								And I provide the ClassId 578 as the path parameter
						
				Scenario: Get one class and validate the response
								When I make a GET request to the GetOneClass endpoint
								Then I validate that the status code is 200
								And I validate that the Id in the response body is 578
								And I valiate that the class term is "Winter"
								