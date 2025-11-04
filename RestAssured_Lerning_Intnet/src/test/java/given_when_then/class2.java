package given_when_then;


import org.testng.annotations.Test;

import com.google.gson.Gson;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.matcher.ResponseAwareMatcher;
import io.restassured.response.Response;

import org.hamcrest.Matcher;
import org.hamcrest.Matchers;
import org.json.JSONObject;

import static org.assertj.core.api.Assertions.assertThat;
import static  org.hamcrest.Matchers.*;
import static org.junit.Assert.assertThat;

import java.util.HashMap;

public class class2 {
	int ID;

	@Test(priority = 1)
	void posting() {
		HashMap<String, Object> data = new HashMap<String, Object>();
		//JSONObject data = new JSONObject();
	
		data.put("address", "Banglore");
		data.put("age", 50);
		data.put("dateofBirth", "2024-01-30");
		data.put("emailId", "aravindkumar@gmail.com");
		data.put("firstName", "Kalyan");
		data.put("gender", "Male");
		data.put("lastName", "Vanaparthi");
		data.put("password", "pass12345");
		data.put("phoneNo", "879245146466645850"); 
		data.put("weight", 50);
		data.put("zipcode", 500075);
	String pra = new Gson().toJson(data);
	System.out.println(pra);
		Response response = RestAssured.given().contentType("application/json").body(pra)
				.when()
				.post("https://lkmdemoaut.accenture.com/AccenSportzRestApi/addNewUser");
		//System.out.println("USER ID > "+ response.jsonPath().getInt("userID"));
		//System.out.println("GREETING > " + response.jsonPath().getString("message"));
		//response.then().log().all();
		//System.out.println(response.jsonPath().getString("firstName"));
		ID = response.jsonPath().getInt("userID");
		response.then().log().all();
		
		System.out.println("----------------------------------------------------------------------------");


	}

	@Test(priority =2 )
	public void existing_checking() {
		System.out.println("chekcing exixtenace");
		
		
		Response res = RestAssured.given()
				.when().get("https://lkmdemoaut.accenture.com/AccenSportzRestApi/getUserDetails?userid=" + ID);

		//res.then().statusCode(200).log().all();
		int id = res.jsonPath().getInt("userID");
		String fname = res.jsonPath().getString("firstName");
		String lname = res.jsonPath().getString("lastName");
		String address = res.jsonPath().getString("address");
		System.out.println(id);
		System.out.println(fname);
		System.out.println(lname);
		System.out.println(address);
		
		
		System.out.println("----------------------------------------------------------------------------");
	}
	
	@Test(priority = 3)
	public void updating() {
		
		System.out.println("-------------------------Updating---------------------------------------------------");
		
		HashMap<String, Object> data = new HashMap<String, Object>();
		
		data.put("address", "Banglore");
		data.put("userID", ID);
		data.put("age", 50);
		data.put("dateofBirth", "2024-01-30");
		data.put("emailId", "aravindkumar@gmail.com");
		data.put("firstName", "Ravi");
		data.put("gender", "Male");
		data.put("lastName", "Vanaparthi");
		data.put("password", "pass12345");
		data.put("phoneNo", "879245146466645850"); 
		data.put("weight", 50);
		data.put("zipcode", 500075);
			
		 
		Response res = RestAssured.given().contentType("application/json").body(data)
		.when().put("https://lkmdemoaut.accenture.com/AccenSportzRestApi/updateUserDataWithPut");
					
		
		//res.then().log().all();
		
		int id = res.jsonPath().getInt("userDetails.userID");
		String fname = res.jsonPath().getString("userDetails.firstName");
		String lname = res.jsonPath().getString("userDetails.lastName");
		String address = res.jsonPath().getString("userDetails.address");
		System.out.println(id);
		System.out.println(fname);
		System.out.println(lname); 
		System.out.println(address);
		
		
		
	}
	
	
	@Test(priority = 4)
	public void deleting() {
		
		
		HashMap data = new HashMap();
		data.put("userID",	ID);
		
		Response res = RestAssured.given().contentType("application/json").body(data)
					.when().delete("https://lkmdemoaut.accenture.com/AccenSportzRestApi/deleteUser");
				res.then().log().all();
				
			System.out.println(res.jsonPath().getString("deletedUser.firstName"));
			System.out.println(res.jsonPath().getInt("deletedUser.userID"));
		
		
		
	}



}
