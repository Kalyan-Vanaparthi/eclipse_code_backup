package ClassMeeet;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.lessThanOrEqualTo;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.containsString;
import java.util.concurrent.TimeUnit;


public class Demo2 {

	@Test(enabled=true, priority = 1)
	void sendRequest() {
		RequestSpecification req =RestAssured.given();
		Response res = req.get("https://lkmdemoaut.accenture.com/AccenSportzRestApi/getUserDetails?userid=30517");
		assertThat(res.getStatusCode(),equalTo(200));

		long rcTime = res.getTimeIn(TimeUnit.SECONDS);
		assertThat("",rcTime,lessThanOrEqualTo(5L));

	}

	@Test(priority = 2)
	void sendAnotherRequest()
	{
		RestAssured.given()
		.when().get("https://lkmdemoaut.accenture.com/AccenSportzRestApi/getUserDetails?userid=30517")
		.then().statusCode(equalTo(400))
		.header("Content-Type", containsString("application"))
		.body(containsString("userID"))
		.body("firstName", equalTo("John"))
		.body("userID", equalTo(30517));
	}







}



