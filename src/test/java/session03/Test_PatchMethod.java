package session03;

import static io.restassured.RestAssured.given;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class Test_PatchMethod {

	@Test()
	public void update()
	{
		JSONObject jsonData = new JSONObject(); 
		jsonData.put("name","Neeraj");
		jsonData.put("job", "Tester");
		
		//baseURI="https://reqres.in/api/users/52";
		given()
			.header("Content-Type","application/json")
			.contentType(ContentType.JSON)
			.body(jsonData.toString())
		.when()
			.patch("https://reqres.in/api/users/52")//****ye 52 id hai it createdwhen we use post method
		//****ye 52 id hai it createdwhen we use post method 
		//ye 52 pathparamerter hai / pathparamerter kis info ko fetch kar na hai
		.then()
			.statusCode(200).log().all();
	}
}
