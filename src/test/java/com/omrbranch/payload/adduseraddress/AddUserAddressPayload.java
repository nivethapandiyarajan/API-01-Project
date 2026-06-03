package com.omrbranch.payload.adduseraddress;
import com.omrbranch.pojo.adduseraddress.AddUserAddress_Input_Pojo;

public class AddUserAddressPayload {
	public AddUserAddress_Input_Pojo addUserAddessPayload(String firstName, String lastName, String mobileNo,
		      String apptName, int stateId, int cityId, int countryId, String zipCode, String address, String addressType) {
		    AddUserAddress_Input_Pojo addUserAddress_Input_Pojo = new AddUserAddress_Input_Pojo(firstName, lastName, mobileNo,
		        apptName, stateId, cityId, countryId, zipCode, address, addressType);
		    return addUserAddress_Input_Pojo;
		  }

}
