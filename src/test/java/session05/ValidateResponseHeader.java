package session05;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ValidateResponseHeader {

	//https://reqres.in/api/users/2
	
	@Test
	public void GetSingleUser()
	{
		RequestSpecification requestSpec = RestAssured.given();
		
		//specify base uri
		requestSpec.baseUri("https://reqres.in/");
		//specify path uri
		requestSpec.basePath("/api/users/2");
		//y dono milke banayge url
		
		//create get request
		Response response = requestSpec.get();
		//validate response header
		String contentType =response.getHeader("Content-Type");
		System.out.println("value of contentType : "+contentType);
		//to validate single attribute use Header or getHeader
		//to return the list of header use headers or getheaders method
		
		//read all the response header attributes/keys and print their values
		Headers headerList = response.getHeaders();
		
		for(Header header : headerList)//forEach loop
		{
			System.out.println(header.getName() +" : " + header.getValue() );
		}
		//validate header content-type, expected value : application/json ; charset=utf-8
		
		Assert.assertEquals(contentType, "application/json; charset=utf-8","Header content type mismatch");
		
	}
}
