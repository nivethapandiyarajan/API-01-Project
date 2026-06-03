package com.omrbranch.utility;
import io.restassured.RestAssured;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
public class BaseClass {
	 protected RequestSpecification reqSpec;
	  protected Response response;

	  // ===============================
	  // INIT
	  // ===============================
	  public void initRestAssured() {

	    // Set Base URI automatically from config
	    RestAssured.baseURI = ConfigManager.getBaseUrl();

	    reqSpec = RestAssured.given().log().all(); // log request by default
	  }

	  // ===============================
	  // AUTH
	  // ===============================
	  public void addBasicAuth() {
	    reqSpec = reqSpec.auth().preemptive().basic(ConfigManager.getUsername(), ConfigManager.getPassword());
	  }

	  public void addBasicAuth(String username, String password) {
	    reqSpec = reqSpec.auth().preemptive().basic(username, password);
	  }

	  // ===============================
	  // HEADERS
	  // ===============================
	  public void addHeaders(Headers headers) {
	    reqSpec = reqSpec.headers(headers);
	  }

	  public void addHeader(String key, String value) {
	    reqSpec = reqSpec.header(key, value);
	  }

	  // ===============================
	  // PAYLOAD
	  // ===============================
	  public void addPayload(Object body) {
	    reqSpec = reqSpec.body(body);
	  }

	  public void addPayload(String body) {
	    reqSpec = reqSpec.body(body);
	  }

	  // ===============================
	  // REQUEST
	  // ===============================
	  public Response sendRequest(String requestType, String endpoint) {

	    switch (requestType.toUpperCase()) {

	    case "GET":
	      response = reqSpec.get(endpoint);
	      break;

	    case "POST":
	      response = reqSpec.post(endpoint);
	      break;

	    case "PUT":
	      response = reqSpec.put(endpoint);
	      break;

	    case "PATCH":
	      response = reqSpec.patch(endpoint);
	      break;

	    case "DELETE":
	      response = reqSpec.delete(endpoint);
	      break;

	    default:
	      throw new IllegalArgumentException("Invalid Request Type: " + requestType);
	    }

	    // log response after execution
	    response.then().log().all();

	    return response;
	  }

	  // ===============================
	  // RESPONSE
	  // ===============================
	  public int getStatusCode(Response response) {
	    return response.getStatusCode();
	  }

	  public String getResponseBody(Response response) {
	    return response.asPrettyString();
	  }
	}