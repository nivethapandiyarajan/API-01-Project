package com.omrbranch.pojo.statelist;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
@lombok.Data
@AllArgsConstructor
@NoArgsConstructor
public class StateList_Output_Pojo {
	public int status;
    public String message;
    public ArrayList<Datum> data;
}
