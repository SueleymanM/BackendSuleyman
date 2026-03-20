@Student
Feature: Create a new student
						This feature will create a new student and validate its data
						
					Scenario: Create and validate student data
							When I create a new student and store its id
							And I get the student using the stored id
							Then I validate the information for the retrieved student