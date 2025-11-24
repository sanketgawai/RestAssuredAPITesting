package session17;


import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

public class JSONObjectUsingJacksonAPI {

	@Test
	public void createUser()
	{
		//****objective -> create JSONObject using jacksonAPI
				//jacksonAPI is library to use serilasation deserilasation
				//seralization -> convert object into ByteSTream, obj into stream of data(JSONData);
				//Deserialization -> convert ByteStream to object;
				//JSONObject user kar ne ke liye -> com.googlecode.json-simple
				//jackson api user kar ne ke liye -> jackson-databind dependecy

		//https://reqres.in/api/users
		
		/*
{
    "firstName": "Prachi",
    "lastName": "Gupta",
    "age": 28,
    "salary": 10000.56,
    "IsMarried": true,
    "TechSkill": {
        "Programming language": ["Java", "C++", "C#"],
        "WebAutomation": "Selenium",
        "API testing": "Rest Assured"
    }
}*/
		//create objectMapper class instance
		ObjectMapper objectMapper = new ObjectMapper();
		//crester object node that is json node
		ObjectNode userDetails = objectMapper.createObjectNode();
		userDetails.put("firstName", "Prerna");
		userDetails.put("firstName", "Gupta");
		userDetails.put("age", 28);
		userDetails.put("salary", 10000.56);
		userDetails.put("IsMarried", false);
		
		ObjectNode techSkill = objectMapper.createObjectNode();
		techSkill.put("Programming language","Java");
		techSkill.put("WebAutomation","Selenium");
		techSkill.put("API testing","Rest Assured");
		
		userDetails.set("TechSkill", techSkill);
		
		//print userDetails JSON Object
	
		String UserDetailsAsString;
		try {
			UserDetailsAsString = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(userDetails);
			System.out.println("Created JSON Node is :"+UserDetailsAsString);
		} catch (JsonProcessingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		
	}
}
