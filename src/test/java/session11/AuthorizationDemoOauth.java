package session11;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class AuthorizationDemoOauth {
	//Oauth2Demo
	static String acessTokes;
	
	//https://api-m.sandbox.paypal.com/v1/oauth2/token
	//we didn't create account here yet

	@Test
	public void getAccessToken()
	{
		String clientId = "abc";
		String clientSecret = "xyz";
		
		RequestSpecification requestSpec = RestAssured.given();
		requestSpec.baseUri("//api-m.sandbox.paypal.com");
		requestSpec.basePath("/v1/oauth2/token");
		
		//Basic authorization
		Response response = requestSpec.auth().preemptive().basic(clientId, clientSecret).post();
		
		response.prettyPrint();//Pretty-print the response body if possible and return it as string
		
		System.out.println(response.statusCode());
		System.out.println(response.statusLine());
		
		Assert.assertEquals(response.statusCode(), 200,"check for response code");
	}
	
	@Test(dependsOnMethods="getAccessToken")
	public void listInvoice()
	{
		//RequestSpecification reqSpec = RestAssured.given();
		Response res =RestAssured.given().auth().oauth2(acessTokes).queryParam("page", "3")
		.queryParam("page_size", "4")
		.queryParam("total_count_required", "true")
		.get("https://api-m.sandbox.paypal.com/vq/invoicing/invoices");
		
		res.prettyPrint();
		
	}
}
