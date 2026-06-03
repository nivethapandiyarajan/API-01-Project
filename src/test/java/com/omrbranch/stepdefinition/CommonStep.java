package com.omrbranch.stepdefinition;

import org.junit.Assert;

import com.omrbranch.globaldata.GlobalDatas;

import io.cucumber.java.en.Then;

public class CommonStep {
	 @Then("User should verify the status code is {int}")
	  public void userShouldVerifyTheStatusCodeIs(int expStatusCode) {
	    int actStatusCode = GlobalDatas.getGlobalDataInstance().getStatusCode();
	    Assert.assertEquals("Verify status Code", expStatusCode, actStatusCode);
	  }

	

}
