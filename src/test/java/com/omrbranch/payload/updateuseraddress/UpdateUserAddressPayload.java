package com.omrbranch.payload.updateuseraddress;

import com.omrbranch.pojo.adduseraddress.AddUserAddress_Input_Pojo;
import com.omrbranch.pojo.updateuseraddress.UpdateUserAddress_Input_Pojo;

public class UpdateUserAddressPayload {
	public UpdateUserAddress_Input_Pojo updateUserAddress_Input_Pojo(String firstName, String lastName, String mobileNo,
		      String apptName, int stateId, int cityId, int countryId, String zipCode, String address, String addressType) {
		UpdateUserAddress_Input_Pojo updateUserAddress_Input_Pojo = new UpdateUserAddress_Input_Pojo(firstName, lastName, mobileNo,
		        apptName, stateId, cityId, countryId, zipCode, address, addressType);
		    return updateUserAddress_Input_Pojo;

}
