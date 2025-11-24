package session12;

import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;

public class DeserrializationJsonDemo {
	
	//seralization -> convert object into ByteSTream, obj into stream of data(JSONData);
	//Deserialization -> convert ByteStream to object;
	
	//response body ko class obj me convert karna hai
	@Test
	public void createUser()
	{
		RequestSpecification requestSpec = RestAssured.given();
		
		requestSpec.baseUri("https://reqres.in");
		requestSpec.basePath("/api/users");
		
		//create request body
		JSONObject jsonData = new JSONObject();
		jsonData.put("name", "prachi");
		jsonData.put("job", "QA");
		
		Response response =requestSpec
			.contentType(ContentType.JSON)
			.body(jsonData.toString())
			.post();
		
		ResponseBody responseBody = response.getBody();
		//Deserialization -> convert ByteStream to object;
		      
		//class<T> IS A GENERIC FORM OF ANY CLASS OF TYPE which is also refered to as templet class
		//ye className hi JSONPostRequestResponse
		JSONPostRequestResponse responseClass = responseBody.as(JSONPostRequestResponse.class);
				   //****jis bhi class me data chhi ye wo class as() me dalo
		Assert.assertEquals(responseClass.name, "prachi","check for name");
		Assert.assertEquals(responseClass.job, "QA","check for QA");
		//****jackson databind ki dependency add karo
		   
	}
}
