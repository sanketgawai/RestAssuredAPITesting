package session06;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;

public class ValidateJsonResponseBody {

	@Test(enabled=false)
	public void userListCheckGeorgeInResponseBody()
	{
		//get RequestSpecification Reference
		RequestSpecification requestSpec = RestAssured.given(); 
		
		//spicify base uri
		requestSpec.baseUri("https://reqres.in/");
		requestSpec.basePath("/api/users?page=2");
		
		//create/perform get request
		Response response = requestSpec.get();
		
		//read response body ->body , getBody both method will return response body
		ResponseBody responseBody =response.getBody();
		
		String responseString = responseBody.asString();//cover to string
		System.out.println("Response body:" + responseString);//print response body
		
		//check for presence of George in response body
		
		//Assert.assertTrue(responseString.contains("George"),"check for presence of George");
		Assert.assertEquals(responseString.contains("George"),true,"check for presence of George");
											//we are expecting true thats why we use here 
	}

	@Test
	public void userListCheckGeorgeByItsJsonPathResponseBody()
	{
		//get RequestSpecification Reference
		RequestSpecification requestSpec = RestAssured.given(); 
		
		//spicify base uri
		requestSpec.baseUri("https://reqres.in/");
		requestSpec.basePath("/api/users?page=2");
		
		//create/perform get request
		Response response = requestSpec.get();
		
		ResponseBody responseBody =response.getBody();//getBody()->return response body
		
		String stringresponseBody = responseBody.asString();
		
		JsonPath jsonPathView = responseBody.jsonPath();
		
//		String firstName = jsonPathView.get("data[4].first_name");
//		Assert.assertEquals(firstName, "George");
		//this error is showing ->java.lang.AssertionError: expected [George] but found [Charles]
		//when this happen mismatch of jsonpath -> 1.print responsebody copy it 
		//past in jsonpathfinder click on Beautify(if it is onesingleline it will be in proper structure)
		//now give proper path
		
		String firstName = jsonPathView.get("data[0].first_name");
		System.out.println(stringresponseBody);
		Assert.assertEquals(firstName, "George","name is mismatch");
	
	}
}
