package session07;

import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.*;

public class session7prac {
	
	@Test
	public void userListCheckGeorgeByitsJsonInResponseBody()
	{
		RequestSpecification requestSpec = RestAssured.given();
		requestSpec.baseUri("https://postman-echo.com");
		requestSpec.basePath("/basic-auth");
		
		Response response = requestSpec.auth().basic("postman","pasword").get();
				
		System.out.println(response.body().asString());
	}
	
}
