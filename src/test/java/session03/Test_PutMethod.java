package session03;

import static io.restassured.RestAssured.given;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class Test_PutMethod {

	@Test()
	public void update()
	{
		JSONObject jsonData = new JSONObject(); 
		jsonData.put("name","Sheetal");
		jsonData.put("job", "teacher");
		
		//baseURI="https://reqres.in/api/users/52";
		given().header("Content-Type","application/json")
		.contentType(ContentType.JSON)
		.body(jsonData.toString())
		.when().put("https://reqres.in/api/users/52")//****ye 52 id hai it createdwhen we use post method
		//****ye 52 id hai it createdwhen we use post method 
		//ye 52 pathparamerter hai / pathparamerter kis info ko fetch kar na hai
		.then().statusCode(200).log().all();
	}
}
