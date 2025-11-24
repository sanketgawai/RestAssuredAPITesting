package session14;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import org.hamcrest.Matchers;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;

public class Prac {

	@Test
	public void validateXmlData()
	{//https://reqres.in/api/users

		JSONObject user1 = new JSONObject();
		{
			user1.put("firstName", "Prachi");
			user1.put("lastName", "Gupta");
			user1.put("age", 28);
			user1.put("salary", "10000.56");
		}
		
		JSONObject user2 = new JSONObject();
		{
			user2.put("firstName", "Prerna");
			user2.put("lastName", "Gupta");
			user2.put("age", 28);
			user2.put("salary", "10000.56");
		}
		
		JSONObject user3 = new JSONObject();
		{
			user3.put("firstName", "Jatin");
			user3.put("lastName", "Gupta");
			user3.put("age", 28);
			user3.put("salary", "10000.56");
		}
		
		JSONArray userPayLoad = new JSONArray();
		userPayLoad.add(user1);
		userPayLoad.add(user2);
		userPayLoad.add(user3);
		
		RequestSpecification requestSpec = RestAssured.given();
		Response response = requestSpec.baseUri("https://reqres.in/api/users")
				.contentType(ContentType.JSON)
				.body(userPayLoad)
				.post();
		
		response.prettyPrint();
		
		ResponseBody responseBody = response.getBody();//getBody()->return response body
		String stringresponseBody = responseBody.asString();
		JsonPath jsonPathView = responseBody.jsonPath();
			
		String firstName = jsonPathView.get("[1].firstName");
		System.out.println(firstName);
		Assert.assertEquals(jsonPathView.get("[1].firstName"), "Prerna","not get proper name");
	}
}
