package session12;

import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;

public class PracTemp1 {

	@Test
	public void createUser()
	{
		RequestSpecification requestSpec = RestAssured.given();
		requestSpec.baseUri("https://reqres.in");
		requestSpec.basePath("/api/users");
		
		JSONObject jsonDate = new JSONObject();
		jsonDate.put("name", "kaido");
		jsonDate.put("job", "QA");
		
		Response response = requestSpec
				.contentType(ContentType.JSON)
				.body(jsonDate.toString())
				.post();
		
		ResponseBody responseBody = response.getBody();
		
		PracTemp2 pracTemp = responseBody.as(PracTemp2.class);
		Assert.assertEquals(pracTemp.name, "kaido","check of name");
	}
}
