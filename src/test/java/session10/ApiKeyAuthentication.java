package session10;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ApiKeyAuthentication {

	// go to this website -> https://openweathermap.org/current
	//we already loged in  by sanket44044@gmail.com, pas ->OpenweatheR@151601
	//in website search ->Built-in geocoding -> API call
	//https://api.openweathermap.org/data/2.5/weather?q={city name}&appid={API key}
	
	@Test
	public void GetWeatherDatByCity()
	{
		//create request Specification
		RequestSpecification requestSpec = RestAssured.given();
		requestSpec.baseUri("https://api.openweathermap.org");
		requestSpec.basePath("/data/2.5/weather");
		requestSpec.queryParam("q", "delhi").queryParam("appid","05b32fa8c8b49f61e3ea6d4151b6ac6b"); 
		Response response = requestSpec.get();		
		
		Assert.assertEquals(response.statusCode(), 200,"not get");
		
		System.out.println("status line : "+response.statusLine());
		System.out.println("Response Body : "+response.body().asString());
		
	}
}
