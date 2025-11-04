package ClassMeeet;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

import com.google.gson.Gson;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class Demo1 {
	int ID;
	
	@Test(priority=0)
	void createUser() {
		 System.out.println("-------- creating user ----------");
		 Map<String,Object> Bodyparams= new HashMap<String,Object>();
		 Bodyparams.put("address", "Banglore");
		 Bodyparams.put("age", 50);
		 Bodyparams.put("dateofBirth", "2024-01-30");
		 Bodyparams.put("emailId", "aravindkumar@gmail.com");
		 Bodyparams.put("firstName", "test");
		 Bodyparams.put("gender", "Male");
		 Bodyparams.put("lastName", "Kumar");
		 Bodyparams.put("password", "pass12345");
		 Bodyparams.put("phoneNo", "8792450580"); 
		 Bodyparams.put("weight", 50);
		 Bodyparams.put("zipcode", 500075);	
		String payload =  new Gson().toJson(Bodyparams);
		Response res= RestAssured.given().header("Content-Type","application/json").body(payload.toString())
				.when().post("https://lkmdemoaut.accenture.com/AccenSportzRestApi/addNewUser");
				res.then().log().all();
	
		 String msg= res.jsonPath().getString("message");
		 System.out.println("message recived : "+msg);
		 // Assert msg
		 int id = res.jsonPath().getInt("userID"); // name of parameter 
		 System.out.println("user id of user created using post method: "+id);
		 ID=id;
		res.then().log().all(); 
		
	}
	
	@Test(priority=1)
	void verifyUserExistance() {
		 System.out.println("-------- verify  user exixtance ----------");
		 RestAssured.given()
			        .when().get("https://lkmdemoaut.accenture.com/AccenSportzRestApi/getUserDetails?userid="+ID)
			        .then().statusCode(200).log().all();
	}
	
	
	@Test(priority=2)
	void updateUser() {
	  System.out.println("-------- UPdating user ----------");
		  Map<String,Object> Bodyparams= new HashMap<String,Object>();
		  Bodyparams.put("address", "Pune");
		  Bodyparams.put("age", 50);
		  Bodyparams.put("dateofBirth", "2024-01-30");
		  Bodyparams.put("emailId", "tester@gmail.com");
		  Bodyparams.put("firstName", "test");
		  Bodyparams.put("gender", "Male");
	  	  Bodyparams.put("lastName", "Kumar");
	  	  Bodyparams.put("password", "pass12345");
	  	  Bodyparams.put("phoneNo", "8792450580"); 
	  	  Bodyparams.put("weight", 50);
	  	  Bodyparams.put("zipcode", 500075);
	  	  String payload = new Gson().toJson(Bodyparams);
	  	  Response res = RestAssured.given().header("Content-type","application/json").contentType(ContentType.JSON).body(payload)
	  			  .when().put("https://lkmdemoaut.accenture.com/AccenSportzRestApi/updateUserDataWithPut");
	 
	  	  String msg= res.jsonPath().getString("message");
	  	  System.out.println("message recived : "+msg);
	
	  	  int id = res.jsonPath().getInt("userDetails.userID"); // name of parameter 
	  	  System.out.println("user id of user created using post method: "+id);
	  	  ID=id;
	}
	
	
	
	@Test(priority=3)
	void verifydataUpdate() {
		System.out.println("***+++++$$$&&&verify  user updtaed detials ----------");
		RestAssured.given()
	        .when().get("https://lkmdemoaut.accenture.com/AccenSportzRestApi/getUserDetails?userid="+ID)
	        .then().statusCode(200).log().all();
	}
	
	
	@Test(priority=4)
	void deleteUser() {
		Map<String,Object> Bodyparams= new HashMap<String,Object>();
		Bodyparams.put("userID", ID);

		String payload = new Gson().toJson(Bodyparams);

		RestAssured.given().header("Content-Type","application/json").body(payload.toString())
				   .when().delete("https://lkmdemoaut.accenture.com/AccenSportzRestApi/deleteUser")
			   	   .then().statusCode(200).log().all();
			System.out.println("---------user deleted succesfully -----------");
	}
	
	
	@Test (priority = 5)
	void verifyUserNoLongerExist() {
		System.out.println("-------- this UserNoLongerExist ----------");
		RestAssured.given()
				   .when().get("https://lkmdemoaut.accenture.com/AccenSportzRestApi/getUserDetails?userid="+ID)
				   .then().statusCode(401).log().all();
	}

}
