package given_when_then;

import org.assertj.core.error.ShouldBeAfterOrEqualTo;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

import io.restassured.RestAssured;
import io.restassured.matcher.ResponseAwareMatcher;
import io.restassured.response.Response;

import org.hamcrest.Matcher;
import org.hamcrest.Matchers;
import static  org.hamcrest.Matchers.*;

import java.util.HashMap;

public class class1 {
	
	@Test
	void getrequest() {
		
		HashMap<String, String> data = new HashMap<String, String>();
		   data.put("name",  "kalyan") ;
		   data.put("job",   "leader") ;
		
		
			Response ress = RestAssured.given().header("Content-type", "application/json", "x-api-key")
												.body(data)
			   .when()
			   		.get("https://reqres.in/api/users");
			
			ress.then().log().all();
			   		
			  
			   		
				
	}



}
