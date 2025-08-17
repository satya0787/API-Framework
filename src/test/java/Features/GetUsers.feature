Feature: Getting user details


Scenario:Verify we are able to view all the user details

		Given proper authorization
		When we users make "viewusersAPI" with GET http request
		Then user should get response code "200"
		And "status" in response body is "OK"