package session15;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class prac {

	@Test
	public void createAuthToken()
	{
		Map<String,String> authToken = new HashMap<String,String>();
		authToken.put("username", "admin");
		authToken.put("password", "password123");
		
		Response response = RestAssured.given()
				.baseUri("https://restful-booker.herokuapp.com/auth")
				.contentType(ContentType.JSON)
				.body(authToken)
				.post();
		response.prettyPrint();
		Assert.assertEquals(response.statusCode(), 201,";not get expected statuscode");
	}
	
	@Test
	public void createUser()
	{
		HashMap<String,Object> userData = new HashMap<String,Object>();
		userData.put("firstName", "Amod");
		userData.put("lastName", "Mahajan");
		userData.put("age", 28);
		userData.put("salary", 10000.56);
		userData.put("IsMarried", true);
		
		ArrayList<String> hobbies = new ArrayList<String>();
		hobbies.add("Music");
		hobbies.add("Computer");
	}
}
