package session14;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.hamcrest.Matcher;
import org.hamcrest.Matchers;

public class ValidateXMLResponse {

//*** how to send xml data as payload and validate it
//
//1**** https://petstore.swagger.io/#/
//	select post ->/per Add a new pet to the store ->tryout
//	can chage json or xml here -> Parameter content type

	@Test
	public void addPet()
	{//ye string me post method ki body copy pest ki hai
		//**website me Parameter content type changet karo json or xml copy body past in string
		String xmlData ="<?xml version=\"1.0\" encoding=\"UTF-8\"?>\r\n"
				+ "<Pet>\r\n"
				+ "	<id>0</id>\r\n"
				+ "	<Category>\r\n"
				+ "		<id>0</id>\r\n"
				+ "		<name>string</name>\r\n"
				+ "	</Category>\r\n"
				+ "	<name>doggie</name>\r\n"
				+ "	<photoUrls>\r\n"
				+ "		<photoUrl>string</photoUrl>\r\n"
				+ "	</photoUrls>\r\n"
				+ "	<tags>\r\n"
				+ "		<Tag>\r\n"
				+ "			<id>0</id>\r\n"
				+ "			<name>string</name>\r\n"
				+ "		</Tag>\r\n"
				+ "	</tags>\r\n"
				+ "	<status>available</status>\r\n"
				+ "</Pet>";
		
		String jsonData ="{\r\n"
				+ "  \"id\": 0,\r\n"
				+ "  \"category\": {\r\n"
				+ "    \"id\": 0,\r\n"
				+ "    \"name\": \"string\"\r\n"
				+ "  },\r\n"
				+ "  \"name\": \"doggie\",\r\n"
				+ "  \"photoUrls\": [\r\n"
				+ "    \"string\"\r\n"
				+ "  ],\r\n"
				+ "  \"tags\": [\r\n"
				+ "    {\r\n"
				+ "      \"id\": 0,\r\n"
				+ "      \"name\": \"string\"\r\n"
				+ "    }\r\n"
				+ "  ],\r\n"
				+ "  \"status\": \"available\"\r\n"
				+ "}";
		//RequestSpecification is interface
		//given method hame RequestSpecification ka ref return karega
		RequestSpecification requestSpec = RestAssured.given();
		requestSpec.baseUri("https://petstore.swagger.io");//*** url us website me tryout karne pe milega
		requestSpec.basePath("/v2/pet");
		
		//specify header
		
		//***json
		//requestSpec.header("accept","application/json");
		//requestSpec.header("Content-Type","application/json");
		//requestSpec.body(jsonData);//*** String me jo bodypayload dala hai wo ref veriable
		
		//***xml
		requestSpec.header("accept","application/xml");
		requestSpec.header("Content-Type","application/xml");
		requestSpec.body(xmlData);
		
		//perform post request
		Response response = requestSpec.post();
		response.prettyPrint();
	
		Assert.assertEquals(response.statusCode(), 200,"check for status code");

		//*** hame responsebody ke name ko validate karna hai
		//*** here to validate this we use assertion for we use hamecrest framework which use matcher class for assertion
		//for that we need to import import org.hamcrest.Matchers;
		response.then().body("Pet.name", Matchers.equalTo("doggiee"));
	}
	
}
