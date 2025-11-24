package session03;

import static io.restassured.RestAssured.given;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class Test_DeleteMethod {

	//https://reqres.in/api/users/2
	
	@Test()
	public void delete()
	{
		JSONObject jsonData = new JSONObject(); 
		jsonData.put("name","Neeraj");
		jsonData.put("job", "Tester");
		
		//baseURI="https://reqres.in/api/users/52";
		given()
			
		.when()
			.delete("https://reqres.in/api/users/52")//****ye 52 id hai it createdwhen we use post method
		//****ye 52 id hai it createdwhen we use post method 
		//ye 52 pathparamerter hai / pathparamerter kis info ko fetch kar na hai
		.then()
			.statusCode(204).log().all();
	}
}
