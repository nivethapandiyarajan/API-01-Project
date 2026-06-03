package com.omrbranch.stepdefinition;

import io.cucumber.java.en.Given;
import org.junit.Assert;

import com.omrbranch.endpoints.Endpoints;
import com.omrbranch.globaldata.GlobalDatas;
import com.omrbranch.pojo.postmanbasicauthlogin.PostmanBasicAuthLogin_Output_Pojo;
import com.omrbranch.utility.BaseClass;

import io.cucumber.java.en.*;
import io.restassured.response.Response;


import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TC001_LoginStep extends BaseClass {
	 Response response;

	@Given("User adds required login headers")
	public void userAddsRequiredLoginHeaders() {
		 initRestAssured();
		    addHeader("accept", "application/json");

	    
	}
	@When("User adds basic authentication for login")
	public void userAddsBasicAuthenticationForLogin() {
	    addBasicAuth();
	}
	@When("User sends {string} request to the login endpoint")
	public void userSendsRequestToTheLoginEndpoint(String reqType) {
		response = sendRequest(reqType, Endpoints.POSTMANBASICAUTHLOGIN);
	    int statusCode = getStatusCode(response);
	    System.out.println(statusCode);
	    GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);
	    
	}

	 @Then("User should verify the login response body contains firstName {string} and save the logtoken")
	 public void userShouldVerifyTheLoginResponseBodyContainsFirstNameAndSaveTheLogtoken(String expFirstName) {
		
		PostmanBasicAuthLogin_Output_Pojo postmanBasicAuthLogin_Output_Pojo = response
		        .as(PostmanBasicAuthLogin_Output_Pojo.class);

		    String first_name = postmanBasicAuthLogin_Output_Pojo.getData().getFirst_name();
		    System.out.println(first_name);
		    Assert.assertEquals("Verify login Endpoint first name", expFirstName, first_name);

		
		
	    	}

}
