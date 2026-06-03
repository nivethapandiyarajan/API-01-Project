package com.omrbranch.stepdefinition;
import java.util.ArrayList;
import java.util.List;

import com.omrbranch.endpoints.Endpoints;
import com.omrbranch.globaldata.GlobalDatas;
import com.omrbranch.payloadobject.PayloadObjectManager;
import com.omrbranch.pojo.citylist.CityList_Input_Pojo;
import com.omrbranch.pojo.citylist.CityList_Output_Pojo;
import com.omrbranch.pojo.statelist.Datum;
import com.omrbranch.pojo.statelist.StateList_Output_Pojo;
import com.omrbranch.utility.BaseClass;

import io.cucumber.java.en.*;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
public class TC002_AddressStep extends BaseClass {
	 Response response;

	  @Given("User adds headers for StateList")
	  public void userAddsHeadersForStateList() {
	    initRestAssured();
	    addHeader("accept", "application/json");
	  }

	  @When("User sends {string} request to StateList endpoint")
	  public void userSendsRequestToStateListEndpoint(String reqType) {
	    response = sendRequest(reqType, Endpoints.STATELIST);
	    int statusCode = getStatusCode(response);
	    GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);
	  }

	  @Then("User should verify the stateList response message matches {string} and save the state id")
	  public void userShouldVerifyTheStateListResponseMessageMatchesAndSaveTheStateId(String expStateName) {
	    StateList_Output_Pojo stateList_Output_Pojo = response.as(StateList_Output_Pojo.class);
	    ArrayList<Datum> stateList = stateList_Output_Pojo.getData();

	    for (Datum eachStateList : stateList) {
	      String stateName = eachStateList.getName();

	      if (stateName.equals(expStateName)) {
	        int stateIdNum = eachStateList.getId();
	        System.out.println(stateIdNum);
	        GlobalDatas.getGlobalDataInstance().setStateIdNum(stateIdNum);
	        GlobalDatas.getGlobalDataInstance().setStateIdText(String.valueOf(stateIdNum));
	        break;

	      }

	    }

	  }

	  @Given("User adds headers for CityList")
	  public void userAddsHeadersForCityList() {
	    // 1. init Rest Assured
	    initRestAssured();

	    // 2. Add Headers
	    List<Header> lstHeader = new ArrayList<>();
	    Header h1 = new Header("accept", "application/json");
	    Header h2 = new Header("Content-Type", "application/json");
	    lstHeader.add(h1);
	    lstHeader.add(h2);

	    Headers headers = new Headers(lstHeader);
	    addHeaders(headers);
	  }

	  @When("User adds request body with state id for city list")
	  public void userAddsRequestBodyWithStateIdForCityList() {
	    CityList_Input_Pojo cityListPayload = PayloadObjectManager.getPayloadInstance().getCityListPayload()
	        .addCityListPayload(GlobalDatas.getGlobalDataInstance().getStateIdText());
	    addPayload(cityListPayload);

	  }

	  @When("User sends {string} request to CityList endpoint")
	  public void userSendsRequestToCityListEndpoint(String reqType) {
	    response = sendRequest(reqType, Endpoints.CITYLIST);
	    int statusCode = getStatusCode(response);
	    GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);
	  }

	  @Then("User should verify the cityList response message matches {string} and save the city id")
	  public void userShouldVerifyTheCityListResponseMessageMatchesAndSaveTheCityId(String expCityName) {
	    CityList_Output_Pojo cityList_Output_Pojo = response.as(CityList_Output_Pojo.class);

	    ArrayList<com.omrbranch.pojo.citylist.Datumm> cityList = cityList_Output_Pojo.getData();

	    for (com.omrbranch.pojo.citylist.Datumm eachCityList : cityList) {
	      String cityName = eachCityList.getName();
	      if (cityName.equals(expCityName)) {
	        int cityIdNum = eachCityList.getId();
	        System.out.println(cityIdNum);
	        GlobalDatas.getGlobalDataInstance().setCityIdNum(cityIdNum);

	        break;
	      }
	    }

	  }

}
