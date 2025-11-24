package prac;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Temp {

	public static void main(String[] args) {
		
		RequestSpecification requestSpec = RestAssured.given();
		requestSpec.baseUri("https://reqres.in/");
		requestSpec.basePath("/api/users/2");
		
		Response response = requestSpec.get();
		
		System.out.println(response.asString());
		JsonPath js = new JsonPath(response.asString());
		System.out.println(js.get("data.email"));	
		
		System.out.println();
		System.out.println(response.getHeaders()); 
		System.out.println();
		System.out.println(response.getHeader("Content-Type"));
		
		System.out.println();
		
		Headers headerList = response.getHeaders();
		for(Header header : headerList)
		{
			System.out.println(header.getName()+" : "+header.getValue());
		}
		
	}
		
}
