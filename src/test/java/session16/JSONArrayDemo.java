package session16;

import static org.testng.Assert.assertEquals;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

public class JSONArrayDemo {

	// an api may accept a JSON Array payload as well
	// for ex : Booking for multiple passengers at once. In this case, we may need to pass multiple JSON Objects within a JSON array
	
	@Test
	public void createUserUsingJSONArray()
	{
//****1.create JSONObject for there user,2.add them to JSONArray,3.use as body payload for creat method
		
		JSONObject user1 = new JSONObject();//to use this we need jsonsample dependency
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
		Response response =requestSpec.baseUri("https://reqres.in/api/users")
		.contentType(ContentType.JSON)
		.post();
		
		response.prettyPrint();
		System.out.println(response.statusLine());
		assertEquals(response.statusCode(), 201,"checks for status");
		System.out.println(userPayLoad);
	}
	
	@Test
	public void createJSONArrayUsingMap()
	{
		//***Map<String, Object> user1 = new HashMap<String, Object>(); -> //This approach declares user1 as a Map, which is an interface representing a collection of key-value pairs. By using Map as the type, you're indicating that user1 is a map, but you're not tied to any specific implementation of the map.
		//***HashMap<String, Object> user1 = new HashMap<String, Object>(); ->//This approach directly declares user1 as a HashMap, which is a concrete implementation of the Map interface. You're explicitly stating that user1 is a HashMap, not just any Map.
	
		//JSONObject user1 = new JSONObject();
		Map<String,Object> user1 = new HashMap<String,Object>();
		{
			user1.put("firstName", "Prachi");
			user1.put("lastName", "Gupta");
			user1.put("age", 28);
			user1.put("salary", "10000.56");
		}
		
		//JSONObject user2 = new JSONObject();
		Map<String,Object> user2 = new HashMap<String,Object>();
		{
			user2.put("firstName", "Prerna");
			user2.put("lastName", "Gupta");
			user2.put("age", 28);
			user2.put("salary", "10000.56");
		}
		
		//JSONObject user3 = new JSONObject();
		Map<String,Object> user3 = new HashMap<String,Object>();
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
		Response response =requestSpec.baseUri("https://reqres.in/api/users")
		.contentType(ContentType.JSON)
		.post();
		
		response.prettyPrint();
		System.out.println(response.statusLine());
		assertEquals(response.statusCode(), 201,"checks for status");
		System.out.println(userPayLoad);
	}

	@Test
	public void createJSONArrayUsingList()
	{
		//***Map<String, Object> user1 = new HashMap<String, Object>(); -> //This approach declares user1 as a Map, which is an interface representing a collection of key-value pairs. By using Map as the type, you're indicating that user1 is a map, but you're not tied to any specific implementation of the map.
		//***HashMap<String, Object> user1 = new HashMap<String, Object>(); ->//This approach directly declares user1 as a HashMap, which is a concrete implementation of the Map interface. You're explicitly stating that user1 is a HashMap, not just any Map.
	
		
		Map<String,Object> user1 = new HashMap<String,Object>();
		{
			user1.put("firstName", "Prachi");
			user1.put("lastName", "Gupta");
			user1.put("age", 28);
			user1.put("salary", "10000.56");
		}
		

		Map<String,Object> user2 = new HashMap<String,Object>();
		{
			user2.put("firstName", "Prerna");
			user2.put("lastName", "Gupta");
			user2.put("age", 28);
			user2.put("salary", "10000.56");
		}


		Map<String,Object> user3 = new HashMap<String,Object>();
		{
			user3.put("firstName", "Jatin");
			user3.put("lastName", "Gupta");
			user3.put("age", 28);
			user3.put("salary", "10000.56");
		}
		
		//***List<Map<String,Object>> jsonArrayListPayLoad = new ArrayList<Map<String,Object>>();
		//***1.List<Map<String,Object>> jsonArrayListPayLoad = new ArrayList<Map<String,Object>>(); is used to create a list of maps. Let's break it down:
		//***2.List<Map<String,Object>>: This part declares a variable named jsonArrayListPayLoad as a list that contains elements of type Map<String, Object>. This means that jsonArrayListPayLoad will hold multiple maps, where each map contains string keys (String) and arbitrary objects (Object) as values.
		List<Map<String,Object>> jsonArrayListPayLoad = new ArrayList<Map<String,Object>>();
		//JSONArray userPayLoad = new JSONArray();
		jsonArrayListPayLoad.add(user1);
		jsonArrayListPayLoad.add(user2);
		jsonArrayListPayLoad.add(user3);
		
		RequestSpecification requestSpec = RestAssured.given();
		Response response =requestSpec.baseUri("https://reqres.in/api/users")
		.contentType(ContentType.JSON)
		.post();
		
		response.prettyPrint();
		System.out.println(response.statusLine());
		assertEquals(response.statusCode(), 201,"checks for status");
		System.out.println(jsonArrayListPayLoad);
		
		//*****--||--*****// jsonpath assertion se valid

		ResponseBody responseBody = response.getBody();//getBody()->return response body
		String stringresponseBody = responseBody.asString();
		JsonPath jsonPathView = responseBody.jsonPath();
			
		String firstName = jsonPathView.get("[1].firstName");
		System.out.println(firstName);
		Assert.assertEquals(jsonPathView.get("[1].firstName"), "Prerna","not get proper name");
	}
}
