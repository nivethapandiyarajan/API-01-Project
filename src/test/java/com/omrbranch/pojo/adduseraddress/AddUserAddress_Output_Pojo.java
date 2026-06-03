package com.omrbranch.pojo.adduseraddress;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@lombok.Data
@AllArgsConstructor
@NoArgsConstructor
public class AddUserAddress_Output_Pojo {
	public int status;
    public String message;
    public int address_id;
}
