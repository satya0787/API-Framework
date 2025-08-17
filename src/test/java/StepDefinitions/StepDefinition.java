package StepDefinitions;

import static io.restassured.RestAssured.given;

import java.io.IOException;

import org.apache.http.client.methods.RequestBuilder;
import org.junit.Assert;

import Utils.ApiResources;
import Utils.BaseTest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import static io.restassured.RestAssured.*;


public class StepDefinition extends BaseTest {
	
	public RequestSpecification res;
	public ResponseSpecification result;
	Response response;

	@Given("proper authorization")
	public void proper_authorization() throws IOException {
	    // Write code here that turns the phrase above into concrete actions
		
		res = BaseTest.Requestspec();
		
	}
	@When("we users make {string} with GET http request")
	public void we_users_make_with_get_http_request(String string) {
	    // Write code here that turns the phrase above into concrete actions
		
		ApiResources ap = ApiResources.valueOf(string);
		
	  response =	given().spec(res).when().get(ap.getResource()).then().extract().response();
	}
	@Then("user should get response code {string}")
	public void user_should_get_response_code(String int1) {
	    // Write code here that turns the phrase above into concrete actions
		String statuscode = response.jsonPath().getString("statuscode");
		Assert.assertEquals(int1, "200");
	}
	@Then("{string} in response body is {string}")
	public void in_response_body_is(String string, String string2) {
	    // Write code here that turns the phrase above into concrete actions
		String status =response.jsonPath().getString(string);
		Assert.assertEquals(string2,"OK");
	}
}
