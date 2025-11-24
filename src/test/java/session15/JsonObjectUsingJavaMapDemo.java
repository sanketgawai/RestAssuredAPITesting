package session15;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class JsonObjectUsingJavaMapDemo {
//1.->https://restful-booker.herokuapp.com/->API Docs
//2.Create JSON Object using java map	
/*{
    "username" : "admin",
    "password" : "password123"
}*/
	@Test(enabled=false)
	public void createAuthToken()
	{
		Map<String,String> authToken = new HashMap<String,String>();
		authToken.put("username","admin");
		authToken.put("password", "password123");
		
		Response response = RestAssured.given()
		.baseUri("https://restful-booker.herokuapp.com/auth")
		.contentType(ContentType.JSON)//or-> requestSpec.header("Content-Type","application/json");
		.body(authToken)
		.post();
		
		response.prettyPrint();
		Assert.assertEquals(response.statusCode(), 201,"not get expected statuscode");
	}
	
	@Test
	public void createUser()
	{
		/*{
			"firstName": "Amod",
			"lastName": "Mahajan",
			"age": 28,
			"salary": 10000.56,
			"IsMarried": true,
			"Hobbies": ["Music", "Computer", "Games"],
			"TechSkill": {
				"Programming language": ["Java", "C++", "C#"],
				"WebAutomation": "Selenium",
				"API testing": "Rest Assured"
			}
		}*/
			
		
		HashMap<String,Object> userData = new HashMap<String,Object>();
		userData.put("firstName", "Amod");
		userData.put("lastName", "Mahajan");
		userData.put("age", 28);
		userData.put("salary", 10000.56);
		userData.put("IsMarried", true);
		
		ArrayList<String> hobbies = new ArrayList<String>();
		hobbies.add("Music");
		hobbies.add("Computer");
		hobbies.add("Games");
		
		userData.put("Hobbies", hobbies);
		
		
		HashMap<String,String> techSkill = new HashMap<String,String>();
		techSkill.put("ProgrammingLanguage", "java");
		techSkill.put("WebAutomation", "Selenium");
		techSkill.put("API testing", "Rest Assured");
		
		userData.put("techSkill", techSkill);
		
		Response response = RestAssured.given()
				.baseUri("https://reqres.in/api/users")
				.contentType(ContentType.JSON)//or-> requestSpec.header("Content-Type","application/json");
				.body(userData)
				.post();
				
				response.prettyPrint();
				Assert.assertEquals(response.statusCode(), 201,"not get expected statuscode");
		
	}
	
	
}
