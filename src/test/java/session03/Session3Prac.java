package session03;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.json.simple.JSONObject;
public class Session3Prac {

	int id;
	@Test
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
	
	@Test
	public void delete()
	{
		given()
			.header("Content-Type","application/json")
			.contentType(ContentType.JSON)
		.when()
			.post("https://reqres.in/api/users/2"+id)
		.then()
			.log().all();
	}

}
