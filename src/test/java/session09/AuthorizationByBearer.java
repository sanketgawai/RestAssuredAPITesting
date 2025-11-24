package session09;

import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class AuthorizationByBearer {

	//*****https://gorest.co.in  -> login with 44044.gmail.com, to get token -> howdy->api token-> RestConsole
	@Test
	public void BearerToken()
	{
		RequestSpecification requestSpec = RestAssured.given();
		requestSpec.baseUri("https://gorest.co.in");
		requestSpec.basePath("/public/v2/users");
		//json obj use karne keliye ye dependency add karna json-simple ->com.googlecode.json-simple

		
		JSONObject payload = new JSONObject();
		payload.put("name", "CodeStudio1");
		payload.put("gender","Female");
		payload.put("email","Code@gmail.com");
		payload.put("status","Active");
		
		String AuthToken ="Bearer f77bf31a038be946615ad74223607e3269148f2ac8320f0fd1b2c73a71d147a2";
		requestSpec.header("Authorization",AuthToken).contentType(ContentType.JSON).body(payload.toJSONString());
		
		Response response = requestSpec.post();
		
		Assert.assertEquals(response.statusCode(), 201);
		
		System.out.println("status line : "+response.statusLine());
		System.out.println("Response Body : "+response.body().asString());
	}
}  


