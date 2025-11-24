package session04;

import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;



public class Session4Prac {

	@Test
	public void checkApi()
	{//https://reqres.in/api/users?page=2
		RequestSpecification requestSpec = RestAssured.given(); 
		requestSpec.baseUri("https://gorest.co.in");
		requestSpec.basePath("/public/v2/users");
		
		JSONObject payload = new JSONObject();
		payload.put("name", "CodeStudio1");
		payload.put("gender","Female");
		payload.put("email","Code@gmail.com");
		payload.put("status","Active");
		String AuthToken ="Bearer f77bf31a038be946615ad74223607e3269148f2ac8320f0fd1b2c73a71d147a2";
		requestSpec.header("Authorization",AuthToken).contentType(ContentType.JSON).body(payload.toJSONString());
		
		Response response = requestSpec.post();
		
		Assert.assertEquals(response.statusCode(), 201);
	}
}
