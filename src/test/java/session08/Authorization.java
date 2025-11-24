package session08;


import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Authorization {

	@Test(enabled=false)
	public void basicAuth()
	{//https://postman-echo.com/basic-auth
		RequestSpecification requestSpec = RestAssured.given();
		requestSpec.baseUri("https://postman-echo.com");
		requestSpec.basePath("/basic-auth");
		
		//Response response = requestSpec.get();
		Response response = requestSpec.auth().basic("postman", "password").get();
		//postman me Authorization me Basic Auth select kar ke username and pass dalo
		
		//****Response response = requestSpec.auth().preemptive().basic("postman", "password").get();
		//to convert no-preemptive to preeemptive	auth().preemptive().basic("postman", "password")
		
		System.out.println("status line : "+response.statusLine());
		System.out.println("Response Body : "+response.body().asString());
		//Authentication -> who y are (ex icard in offce)
		//Authorisation -> what are y can acesses
		
		//basic Authorisation is two type
		//no preemptive : do pair of request response jayega first me user pass nahi jayega
		//1st me jab server se unauthorise ka message ayega to fir ye user id pass dega
		//header me info jayegi
		//preemptive : me first time me hi credential diya ja tahai server ko chahiya ki nahi wo dekh lega 
	}
	//***** https://httpbin.org/ -> fake api authentication also
	//Digest Authentication
	
	@Test
	public void digestAuth()
	{//https://postman-echo.com/basic-auth
		RequestSpecification requestSpec = RestAssured.given();
		requestSpec.baseUri("https://httpbin.org");
		requestSpec.basePath("/digest-auth/undefined/kaido/kaido");
		
		//Response response = requestSpec.get();
		Response response = requestSpec.auth().digest("kaido", "kaido").get();
		
		Assert.assertEquals(response.statusCode(), 200);
	
		System.out.println("status line : "+response.statusLine());
		System.out.println("Response Body : "+response.body().asString());
 	}
	//body for bearer token
//	{
//	    "name":"CodeStudio1",
//	    "gender":"Female",
//	    "email":"Code@gmail.com",
//	    "status": "Active"
//	}
}

