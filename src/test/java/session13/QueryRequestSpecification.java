package session13;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.QueryableRequestSpecification;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.SpecificationQuerier;

public class QueryRequestSpecification {

	@Test
	public void createUser()
	{
		
		JSONObject jsonData = new JSONObject();
		jsonData.put("name", "Rekha");
		jsonData.put("job", "QA");
		
		RequestSpecification requestSpec = RestAssured.given();
		//requestSpec.baseUri("https://reqres.in");
		//requestSpec.basePath("/api/users");
		//requestSpec.contentType(ContentType.JSON);
		//requestSpec.body(jsonData.toString());
		
		requestSpec.baseUri("https://reqres.in")
		.basePath("/api/users")
		.contentType(ContentType.JSON)
		.body(jsonData.toString());
		
		Response respone = requestSpec.post();
		
		//| interface| //query detail from request specification
		QueryableRequestSpecification queryRequest = SpecificationQuerier.query(requestSpec);
		
		//get base URI
		String retriveBaseURI = queryRequest.getBaseUri();
		System.out.println("Base URI :"+ retriveBaseURI);
		//get basePath
		String retriveBasePath = queryRequest.getBasePath();
		System.out.println("Base path :"+ retriveBasePath);
		//get body
		String retriveBody = queryRequest.getBody();
		System.out.println("Body :"+retriveBody);
		
		//get request header
		Headers allHeaders = queryRequest.getHeaders();
		System.out.println("---------------REQUEST HEADER----------------\n");
		for(Header h : allHeaders)
		{
			System.out.println("header name :"+ h.getName()+"header value :"+ h.getValue());
		}
	}
	
}
