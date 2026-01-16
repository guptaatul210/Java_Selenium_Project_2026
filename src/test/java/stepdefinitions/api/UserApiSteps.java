package stepdefinitions.api;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import Base.ApiBase;
import io.opentelemetry.api.trace.StatusCode;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

public class UserApiSteps extends ApiBase{

		@Test
		public void testCase02() {
			baseURI = "https://jsonplaceholder.typicode.com/posts";

		    given().queryParam("?page", 2)
		    .when().get()
		    .then().statusCode(200);
		    
		}
		
		@Test
		public void postCase() {
			JSONObject jsonData = new JSONObject();
			jsonData.put("title", "Put Method from Automation");
			jsonData.put("body", "I am adding new data using Automation");
			
			baseURI = "https://jsonplaceholder.typicode.com/posts";
			given().header("content-type","application/json").
			contentType(ContentType.JSON).
			body(jsonData.toJSONString()).
			when().post().
			then().statusCode(201);
			
		}
		
		@Test
		public void postCase2() {
		 JSONObject jsonData = new JSONObject();
		    jsonData.put("title", "Put Method from Automation");
		    jsonData.put("body", "I am adding new data using Automation");
		    jsonData.put("userId", 1);
		    initApi("config");
		    Response res = sendPost("/posts", jsonData.toJSONString());

		    System.out.println("Status code: " + res.statusCode());

		    res.then().statusCode(201);
		}
		
		@Test
		public void putCase() {
			 JSONObject jsonData = new JSONObject();
			    jsonData.put("title", "Updating the Method from Automation");
			    jsonData.put("body", "I am updating new data using Automation");
			    //jsonData.put("id", 100);
			    initApi("config");
			    Response res = sendPut("/posts/100", jsonData.toJSONString());

			    System.out.println("Status code: " + res.statusCode());

			    res.then().statusCode(200);
			}
		
		@Test
		public void patchCase() {
			 JSONObject jsonData = new JSONObject();
			    jsonData.put("title", "Updating the Method from Automation");
			    jsonData.put("body", "I am updating new data using Automation");
			    //jsonData.put("id", 100);
			    initApi("config");
			    Response res = sendPatch("/posts/100", jsonData.toJSONString());

			    System.out.println("Status code: " + res.statusCode());

			    res.then().statusCode(200);
			}
		
		@Test
		public void deleteCase() {
			 
			    initApi("config");
			    Response res = sendDelete("/posts/100");

			    System.out.println("Status code: " + res.statusCode());

			    res.then().statusCode(200);
			}
			
		@Test
		public void validateJSONResponse() {
			
			initApi("config");
		}
}
