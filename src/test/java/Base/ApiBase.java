package Base;


import utils.ConfigReader;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.ParseException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.mongodb.util.JSONParseException;

import groovy.json.JsonParser;
import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class ApiBase {

    protected RequestSpecification request;
    protected Response response;
    protected String baseUrl;
    
    private static final Logger logger = LogManager.getLogger(ApiBase.class);

    /**
     * Initialize API base with environment name
     * @param env environment name (dev/qa/prod)
     */
    public void initApi(String env) {
        // Load config for environment
        //ConfigReader config = new ConfigReader(env);
        this.baseUrl = ConfigReader.get("apiUrl");

        // Set base URI in RestAssured
        RestAssured.baseURI = this.baseUrl;

        // Initialize request with default headers
        this.request = RestAssured.given()
                .header("Content-Type", "application/json")
                .log().all();  // logs request details
    }
    
    public void setURI(String uri) {
        RestAssured.baseURI = uri;
        request = RestAssured.given().log().all();
    }
    
    public static Map<String, String> defaultHeaders() {
        Map<String, String> headers = new HashMap<>();
        headers.put("Accept", "application/json");
        headers.put("Content-Type", "application/json");
        return headers;
    }

    /**
     * Send GET request
     * @param endpoint API endpoint (e.g., "/search?q=keyword")
     * @return Response object
     */
    public Response sendGet(String endpoint) {
        response = request.get(endpoint);
        response.then().log().all(); // logs response
        return response;
    }
    
    
    

    /**
     * Send POST request with body
     * @param endpoint API endpoint
     * @param body JSON body as String or Object
     * @return Response object
     */
    public Response sendPost(String endpoint, Object body) {
        response = request.body(body).post(endpoint);
        response.then().log().all();
        return response;
    }

    /**
     * Send PUT request with body
     */
    public Response sendPut(String endpoint, Object body) {
        response = request.body(body).put(endpoint);
        response.then().log().all();
        return response;
    }

    /**
     * Send Patch request with body
     */
    public Response sendPatch(String endpoint, Object body) {
        response = request.body(body).patch(endpoint);
        response.then().log().all();
        return response;
    }
    /**
     * Send DELETE request
     */
    public Response sendDelete(String endpoint) {
        response = request.delete(endpoint);
        response.then().log().all();
        return response;
    }

    /**
     * Get last response
     */
    public Response getResponse() {
        return response;
    }

    /**
     * Add custom headers to the request
     */
    public void addHeader(String key, String value) {
        request.header(key, value);
    }

    /**
     * Add authentication (Bearer token)
     */
    public void addBearerToken(String token) {
        request.auth().oauth2(token);
    }

    /**
     * Reset request spec (optional, useful for new calls)
     */
    public void resetRequest() {
        request = RestAssured.given().header("Content-Type", "application/json").log().all();
    }
    
    /**
     * This is postRequest method,: This method is used to create the resources
     * 
     * @param payLoad string,resource
     * @return response of request
     */
    
    public Response postRequest(HashMap<String,String> headers, String payLoad, String resource) {
    	try {
    		response = null;
    		response = RestAssured.given(request).headers(headers).body(payLoad).request(Method.POST,resource);
    		logger.info("This method is used to perform post operation");
    	}catch(Exception e) {
    		logger.info("Getting exception" +e);
    	}
    	return response;
    }
    
    /**
     * This is getRequest method: This method is used to perform get operation
     * with token auth API
     * 
     * @param url, token
     * @return response
     */
    
    public Response getRequestWithToken(HashMap<String,String> headers, String resource, String accessToken) {
    	try {
    		response =null;
    		response = RestAssured.given(request).headers(headers).auth().preemptive().oauth2(accessToken).request(Method.GET,resource);
    		logger.info("This method is used to perform Get operation with token auth");
    	}catch(Exception e) {
    		logger.info("Getting exception" +e);
    	}
    	return response;
    }
    
    public Response getRequest(Map<String, String> headers, String endpoint) {

        logger.info("Executing GET request");
        logger.info("Endpoint: " + endpoint);

        response = request
                .headers(headers)
                .get(endpoint)
                .then()
                .log().all()
                .extract()
                .response();

        return response;
    }
    
    /**
     * This is postRequest method: This method is used to create the resource
     *  
     * @param payLoad map, resource
     * @return response of request
     */
    
    public Response postRequest(HashMap<String,String> headers, HashMap<String, String> payLoad, String resource) {
    	try {
    		response =null;
    		response = RestAssured.given(request).headers(headers).body(payLoad).request(Method.POST,resource);
    		logger.info("This method is used to perform Post operationby passing the body of map");
    	}catch(Exception e) {
    		logger.info("Getting exception" +e);
    	}
    	return response;
    }
    
    
    public Response postRequest(HashMap<String,String> headers, JSONObject payLoad, String resource) {
    	try {
    		response =null;
    		response = RestAssured.given(request).headers(headers).body(payLoad).request(Method.POST,resource);
    		logger.info("This method is used to perform Post operationby passing the body of map");
    	}catch(Exception e) {
    		logger.info("Getting exception" +e);
    	}
    	return response;
    }
    
	public Response postRequest(Map<String, String> headers,
				            Object body,
				            String endpoint) {
				
				logger.info("Executing POST request");
				logger.info("Endpoint: " + endpoint);
				
				response = request
				.headers(headers)
				.body(body)
				.post(endpoint)
				.then()
				.log().all()
				.extract()
				.response();
				
				return response;
				}
    
    /**
     * This is putRequest method: This method is used to update the resource
     *  
     * @param queryparam map, payLoad map, resource
     * @return response of request
     */
    
    public Response putRequest(HashMap<String,String> headers,HashMap<String,String> params, HashMap<String, String> payLoad, String resource) {
    	try {
    		response =null;
    		response = RestAssured.given(request).headers(headers).queryParams(params).body(payLoad).request(Method.PUT,resource);
    		logger.info("This method is used to perform Put operationby passing the body of map");
    	}catch(Exception e) {
    		logger.info("Getting exception" +e);
    	}
    	return response;
    }
    
    /**
     * This is putRequest method: This method is used to update the resource
     *  
     * @param queryparam map, payLoad map, resource
     * @return response of request
     */
    
    public Response putRequest(HashMap<String,String> headers, String resource) {
    	try {
    		response =null;
    		response = RestAssured.given(request).headers(headers).request(Method.PUT,resource);
    		logger.info("This method is used to perform Put operationby passing the body of map");
    	}catch(Exception e) {
    		logger.info("Getting exception" +e);
    	}
    	return response;
    }
    
    /**
     * This is putRequest method: This method is used to update the resource
     *  
     * @param queryparam map, payLoad map, resource
     * @return response of request
     */
    
    public Response putRequest(HashMap<String,String> headers,HashMap<String,String> params, String payLoad, String resource) {
    	try {
    		response =null;
    		response = RestAssured.given(request).headers(headers).queryParams(params).body(payLoad).request(Method.PUT,resource);
    		logger.info("This method is used to perform Put operationby passing the body of map");
    	}catch(Exception e) {
    		logger.info("Getting exception" +e);
    	}
    	return response;
    }
    
    public Response putRequest(HashMap<String,String> headers,HashMap<String,String> params, Object payLoad, String resource) {
    	try {
    		response =null;
    		response = RestAssured.given(request).headers(headers).queryParams(params).body(payLoad).request(Method.PUT,resource);
    		logger.info("This method is used to perform Put operationby passing the body of map");
    	}catch(Exception e) {
    		logger.info("Getting exception" +e);
    	}
    	return response;
    }
    
    /**
     * This is patchRequest method: This method is used to update the resource partially
     *  
     * @param queryparam map, payLoad map, resource
     * @return response of request
     */
    
    public Response patchRequest(HashMap<String,String> headers,HashMap<String,String> params, HashMap<String,String> payLoad, String resource) {
    	try {
    		response =null;
    		response = RestAssured.given(request).headers(headers).queryParams(params).body(payLoad).request(Method.PATCH,resource);
    		logger.info("This method is used to perform Patch operationby passing the body of map");
    	}catch(Exception e) {
    		logger.info("Getting exception" +e);
    	}
    	return response;
    }
    
    /**
     * This is patchRequest method: This method is used to update the resource partially
     *  
     * @param queryparam map, payLoad map, resource
     * @return response of request
     */
    
    public Response patchRequest(HashMap<String,String> headers,HashMap<String,String> params, String payLoad, String resource) {
    	try {
    		response =null;
    		response = RestAssured.given(request).headers(headers).queryParams(params).body(payLoad).request(Method.PATCH,resource);
    		logger.info("This method is used to perform Patch operationby passing the body of map");
    	}catch(Exception e) {
    		logger.info("Getting exception" +e);
    	}
    	return response;
    }
    
    /**
     * This is patchRequest method: This method is used to update the resource partially
     *  
     * @param queryparam map, payLoad map, resource
     * @return response of request
     */
    
    public Response patchRequest(HashMap<String,String> headers,HashMap<String,String> params, Object payLoad, String resource) {
    	try {
    		response =null;
    		response = RestAssured.given(request).headers(headers).queryParams(params).body(payLoad).request(Method.PATCH,resource);
    		logger.info("This method is used to perform Patch operationby passing the body of map");
    	}catch(Exception e) {
    		logger.info("Getting exception" +e);
    	}
    	return response;
    }
    
    /**
     * This is deleteRequest method: This method is used to delete the resource partially
     *  
     * @param queryparam map, payLoad map, resource
     * @return response of request
     */
    
    public Response deleteRequest(HashMap<String,String> headers,HashMap<String,String> params, String resource) {
    	try {
    		response =null;
    		response = RestAssured.given(request).headers(headers).queryParams(params).request(Method.DELETE,resource);
    		logger.info("This method is used to perform Delete operationby passing the body of map");
    	}catch(Exception e) {
    		logger.info("Getting exception" +e);
    	}
    	return response;
    }
    
    /**
     * This is deleteRequest method: This method is used to delete the resource partially
     *  
     * @param queryparam map, payLoad map, resource
     * @return response of request
     */
    
    public Response deleteRequest(HashMap<String,String> headers, String resource) {
    	try {
    		response =null;
    		response = RestAssured.given(request).headers(headers).request(Method.DELETE,resource);
    		logger.info("This method is used to perform Delete operationby passing the body of map");
    	}catch(Exception e) {
    		logger.info("Getting exception" +e);
    	}
    	return response;
    }
    
    /**
     * This is convertStringToJsonObject method: This method is used to Convert JSON String to JSON Object
     *  
     * @param queryparam map, payLoad map, resource
     * @return response of request
     * @throws org.json.simple.parser.ParseException 
     */
    
    public JSONObject convertStringToJsonObject(String json) throws ParseException, org.json.simple.parser.ParseException {
        JSONParser parser = new JSONParser();
        return (JSONObject) parser.parse(json);
    }
    
    /**
     * This is convertObjectToJsonObject method: This method is used to Convert Object to JSON Object
     *  
     * @param Object obj
     * @return response of request
     */
    
    public static Object convertObjectToJsonObject(Object obj){
    	Gson gson = new Gson();
    	return gson.toJson(obj);
    }
    
    /**
     * This is readFileAsString method: This method is used to read JSON file as String
     *  
     * @param Object obj
     * @return response of request
     */
    
    public static String readFileAsString(String file) throws Exception{
    	return new String(Files.readAllBytes(Paths.get(file)));
    }
    
    /**
     * This is uploadFile method: This method is used to upload file
     *  
     * @param Object obj
     * @return response of request
     */
    
    public Response uploadFile(String filepath, String resource){
    	File file = new File(filepath);
    	response = RestAssured.given().multiPart(file).request(Method.POST,resource);
    	return response;
    }
    
    /**
     * This is getResponseList method: This method is used to return list of object from json
     *  
     * @param Response, ResponseKey
     * @return List of Object
     */
    
    public List<String> getResponseList(Response response, String responseKey){
    	return response.jsonPath().getList(responseKey);
    }
    
    /**
     * This is getResponseAttribute method: This method is used to return list of object from json
     *  
     * @param Response, ResponseKey
     * @return List of Object
     */
    
    public static Object getResponseAttribute(Response response, String responseKey){
    	return response.jsonPath().get(responseKey);
    }
    
    /**
     * This is getResponseString method: This method is used to return String from response
     *  
     * @param Response, ResponseKey
     * @return String of Attribute
     */
    
    public static Object getResponseWithJsonPath(Response response, String path){
    	return response.jsonPath().get(path);
    }
    
    /**
     * This is getResponseMap method: This method is used to return Map of object from JSON
     *  
     * @param Response, ResponseKey
     * @return Map of Object
     */
    
    public static HashMap<Object, Object> getResponseMap(Response response, String responseKey){
    	return (HashMap<Object, Object>) response.jsonPath().getMap(responseKey);
    }
    
    /**
     * This is getResponseListofXML method: This method is used to return List of object from XML
     *  
     * @param Response, ResponseKey
     * @return Map of Object
     */
    
    public Map<String, Object> getResponseMapFromXML(Response response, String responseKey) {
        return response.xmlPath().getMap(responseKey);
    }
    
    /**
     * This is getAccessToken method: This method is used to retrieve the access token
     *  
     * @param URI
     * @param ContentType
     * @param authorization
     * @param Cookie      
     * @return String accessToken
     * @throws Exception
     */
    
//    public String getOAuthTokenold(String URI, String pathParam, String body, String conentType, String authorization, String cookie) {
//    	 
//    	RestAssuredAPI.setURI(URI);
//    	HashMap<String, String> headers = RestAssuredAPI.defaultHeaders();
//    	headers.put("Content-Type", conentType);
//    	headers.put("Authorization", authorization);
//    	headers.put("Cookie", cookie);
//    	io.restassured.response.Response res = RestAssuredAPI.postRequest(headers, body, pathParam);
//    	String s = res.asString();
//    	JsonPath js = new JsonPath(s);
//    	String accessToken = js.getString("access_token");
//    	logger.info("OAuth access token :" +accessToken);
//    	return accessToken;
//    }
    
	 public String getOAuthToken(String uri,
		            			String pathParam,
					            String body,
					            String contentType,
					            String authorization,
					            String cookie) {
		        ApiBase apibase = new ApiBase();
		        apibase.setURI(uri);
				
				Map<String, String> headers = apibase.defaultHeaders();
				headers.put("Content-Type", contentType);
				headers.put("Authorization", authorization);
				
				if (cookie != null && !cookie.isEmpty()) {
				headers.put("Cookie", cookie);
				}
				
				Response response = apibase.postRequest(headers, body, pathParam);
				
				// ✅ Validate response
				if (response.getStatusCode() != 200) {
				throw new RuntimeException(
				"Failed to get OAuth token. Status code: " + response.getStatusCode()
				);
				}
				
				// ✅ Parse response safely
				String accessToken = response.jsonPath().getString("access_token");
				
				if (accessToken == null) {
				throw new RuntimeException("access_token not found in OAuth response");
				}
				
				logger.info("OAuth token generated successfully");
				
				return accessToken;
				}
		
    
    /**
     * This is validateAccessToken method: This method is used to validate the access token
     *  
     * @param validateURI
     * @param accessToken
     * @param Cookie     
     * @param pathParam 
     * @return String responseStatusToken
     * 
     */
    
//    public String validateAccessToken(String validateURI,String accessToken,  String cookie, String pathParam) {
//    	 
//    	setURI(validateURI);
//    	HashMap<String, String> headers = defaultHeaders();
//    	
//    	headers.put("Authorization", "Bearer"+accessToken);
//    	headers.put("Cookie", cookie);
//    	Response getResponse = getRequest(pathParam, headers);
//    	logger.info(getResponse.asString());
//    	logger.info("Response Body is : " + getResponse.getBody().asString());
//    	logger.info("Response Body is : " + getResponse.asString());
//    	logger.info("Status of get request is : " + getResponse.getStatusCode());
//    	String responseStatusCode = String.valueOf(getResponse.getStatusCode());
//    	return responseStatusCode;
//    }
    
    public int validateAccessToken(String validateURI,
            String accessToken,
            String cookie,
            String pathParam) {

			// Set base URI
			setURI(validateURI);
			
			// Prepare headers
			Map<String, String> headers = defaultHeaders();
			headers.put("Authorization", "Bearer " + accessToken);
			
			if (cookie != null && !cookie.isEmpty()) {
			headers.put("Cookie", cookie);
			}
			
			// Send GET request
			Response response = getRequest(headers, pathParam);
			
			// Logging
			logger.info("Validate Token Response: " + response.asString());
			logger.info("Status Code: " + response.getStatusCode());
			
			return response.getStatusCode();
    		}

}
