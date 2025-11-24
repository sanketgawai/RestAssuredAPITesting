package session04;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
public class CheckForValidResponse {
//	https://reqres.in/api/users/2
	
	@Test(enabled=false)
	public void GetSingleUser()
	{
	//****note : Every Request in Rest-Assured library is represented by an interface called RequestSpecification
		//This interface allow to modify the request, like adding headers or adding authentication deatils. 
		RestAssured.baseURI="https://reqres.in/api/users/2";

		//Get RequestSpecification of the request
		//RequestSpecification is interface
		RequestSpecification requestSpec = RestAssured.given();
		//call get method
		Response response =requestSpec.get();
		//get response code
		int statusCode = response.getStatusCode();
		
		//validdate actual statusCode with expected statusCode
		
		Assert.assertEquals(statusCode, 200,"Correct status code not received");
		String statusLine =response.getStatusLine();
		System.out.println("print: "+statusLine);
		Assert.assertEquals(statusLine, "HTTP/1.1 200 OK","incorrect status line received");
		//in statusLine we get protocol,status code and string 
		 System.out.println(requestSpec.log().all());
	}
	
	@Test(enabled=false)
	public void GetSingleUserUsingValidatableResponse()//****other way
	{
 
		RestAssured.baseURI="https://reqres.in/api/users/2";

		RequestSpecification requestSpec = RestAssured.given();
		//call get method
		Response response =requestSpec.get();
		
		ValidatableResponse validateRes = response.then();
		
		validateRes.statusCode(200);
		validateRes.statusLine("HTTP/1.1 200 OK");
	}
	
	@Test
	public void GetSingleUser_BDDStyle()
	{
		given()
		
		.when()
			.get("https://reqres.in/api/users/2")
		.then()
			.statusCode(200)
			.statusLine("HTTP/1.1 200 OK");
	}
}
