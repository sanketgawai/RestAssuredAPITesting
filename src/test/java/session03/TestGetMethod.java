package session03;

import org.testng.annotations.Test;

//import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import io.restassured.response.Response;
import junit.framework.Assert;

public class TestGetMethod {
//***** each time we have to use RestAssured. to skip it and write .code directly 
//change the import import io.restassured.RestAssured; to import static io.restassured.RestAssured.*; 	
	
	@Test
	public void test01()
	{
		//Response response =RestAssured.get("https://reqres.in/api/users?page=2");
		Response response =get("https://reqres.in/api/users?page=2");
		System.out.println("Response code : "+ response.getStatusCode());
		System.out.println("Response body :"+ response.getBody().asString());
		System.out.println("Response time :"+ response.time());
		System.out.println("Response header :"+ response.getHeader("Content-Type"));
		
		//valid status code
		int expectedStatusCode =200;
		int statuscode = response.getStatusCode();
		Assert.assertEquals(expectedStatusCode, statuscode);
	}
	
	@Test()
	public void test02()
	{
		//RestAssured.baseURI="https://reqres.in/api/users";
		//RestAssured.given()
		baseURI="https://reqres.in/api/users";
		given()
		.queryParam("page", 2)
		.when().get()
		.then().statusCode(200);
	}
	
	
}
