package session07;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class QueryParameterDemo {

	@Test
	public void filterData()
	{
		//Get Request Specification fo rthe given request
		RequestSpecification requestSpec = RestAssured.given();
		//RequestSpecification is interface can't creat obj,= RestAssured.given(); ye RequestSpecification ka ref return karega obj me save karenge  
		
		//specify uri
		requestSpec.baseUri("https://reqres.in");
		requestSpec.basePath("/api/users");
		//****requestSpec.queryParam("page",2);//filter all data on page 2
		requestSpec.queryParam("page",2).queryParam("id", 10);//filter only data present on id=10 on page 2
		
		Response response = requestSpec.get();//perform get request
		
		String responseBodyString = response.getBody().asString();//read body
		
		JsonPath jsonPathView = response.jsonPath();//jsonPath() it will give you json path
		System.out.println(responseBodyString);
		
		String firstName = jsonPathView.get("data.first_name");//responseBodyString jsonpath me dalke  path copy kiya
		
		Assert.assertEquals(firstName, "Byron","Verify firstName");
	}
}
