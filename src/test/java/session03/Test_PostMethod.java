package session03;

import javax.annotation.meta.When;

import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

//import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

import java.util.HashMap;

public class Test_PostMethod {
	int id;
	@Test(enabled=false)
	public void test03()
	{
		JSONObject jsonData = new JSONObject(); 
		jsonData.put("name","Prachi");
		jsonData.put("job", "qa");
		
		baseURI="https://reqres.in/api/users";
		given().header("Content-Type","application/json")
		.contentType(ContentType.JSON).
		body(jsonData.toString())
		.when().post()
		.then().statusCode(201).log().all();
	}
	
	@Test(enabled=false)
	public void update()
	{
		JSONObject jsonData = new JSONObject(); 
		jsonData.put("name","Sheetal");
		jsonData.put("job", "teacher");
		
		//baseURI="https://reqres.in/api/users/2";
		given().header("Content-Type","application/json")
		.contentType(ContentType.JSON)
		.body(jsonData.toString())
		.when().put("https://reqres.in/api/users/2")
		.then().statusCode(200).log().all();
	}
	
	@Test(enabled=false)
	public void creatUser()
	{
		HashMap data = new HashMap();
		data.put("name", "pavan");
		data.put("job", "trainer");
		
		//we have to pass prerequist bec this is post , so contain type and body
		id =given()//contentTpe import in which argu is contentType
			.contentType("application/json")
			.contentType(ContentType.JSON)
			.body(data.toString())// body import in which argu is byte[] body
		.when()
			.post("https://reqres.in/api/users")// post import in which argu is empty
			.jsonPath().getInt("id");
	}
	
	@Test(priority=1)
	public void create()
	{
		JSONObject data = new JSONObject();
		data.put("name", "kaido");
		data.put("job", "empire");
		
		id =given()
			.header("Content-Type","application/json")
			.contentType(ContentType.JSON)
			.body(data.toString())
		.when()
			.post("https://reqres.in/api/users")
			.jsonPath().getInt("id");
		
		
	}
	@Test(priority=2)
	void deleteUser()
	{
				
		//we have to pass prerequist bec this is post , so contain type and body
		given()//contentTpe import in which argu is contentType
			.contentType("application/json")//means konse type me data send kiya .put("name","John")
		.when()
			//.put("https://reqres.in/api/users/2")
		.delete("https://reqres.in/api/users/"+id)
			.then()
			.statusCode(204)
			.log().all();
	}
	
	@Test
	public void testWithRequestSpecification()
	{
		JSONObject jsonData = new JSONObject();
		jsonData.put("name", "Sheetal");
		jsonData.put("job", "teacher");
		
		RequestSpecification requestSpec = RestAssured.given();
		requestSpec.baseUri("https://reqres.in/");
		requestSpec.basePath("/api/users");
	    requestSpec.body(jsonData.toString());
	    
		Response response = requestSpec.post();
		
		System.out.println(response.statusCode());	
		System.out.println(response.detailedCookies());
		Assert.assertEquals(response.statusCode(), 201);
	
	}
}
