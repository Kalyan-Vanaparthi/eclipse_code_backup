
package stepDefinition;	
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class restassure_stepdefinition {

	String URI;
	RequestSpecification request;
	Response response;
	@Given("The ReqRes API URI for Get method {string}")
	public void the_req_res_api_uri_for_get_method(String string) {
		URI ="https://reqres.in/api/users?page=2";
		request = RestAssured.given();
	}
	@When("The ReqRes info Get in Json format")
	public void the_req_res_info_get_in_json_format() {
		response = request.when().get(URI);
	}
	@Then("The Response code is returned as to be {int}")
	public void the_response_code_is_returned_as_to_be(Integer int1) {
		response.then().log().all().statusCode(200);
	}
}