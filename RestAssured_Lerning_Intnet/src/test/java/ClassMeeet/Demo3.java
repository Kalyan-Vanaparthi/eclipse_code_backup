package ClassMeeet;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class Demo3 {

	@Test
	void singleHeader()
	{
		RestAssured.given().header("Content-Type","application/json")
		.when().get("https://reqres.in/api/users?page=2").then().log().all().statusCode(200);      
	}


	@Test
	void mulipleheader()
	{
		RestAssured.given().header("Content-Type","application/json","x-api-key"," reqres-free-v1")
		.when().get("https://reqres.in/api/users?page=2").then().log().all().statusCode(200);      
	}




	@Test
	void mulipleheaderusingMap()
	{
		Map<String, Object> headermap= new HashMap<String, Object>();
		headermap.put("Content-Type","application/json");
		headermap.put("x-api-key"," reqres-free-v1");
		headermap.put("Connection", "keep-alive");
		RestAssured.given().headers(headermap)
		.when().get("https://reqres.in/api/users?page=2").then().log().all().statusCode(200);      
	}

}
