package com.omrbranch.globaldata;
import lombok.Data;

@Data
public class GlobalDatas {
	 private static GlobalDatas globalDatas;
	  private int statusCode;
	  private String logToken;
	  private int stateIdNum;
	  private int cityIdNum;
	  private String stateIdText;

	  private GlobalDatas() {
	  }

	  public static GlobalDatas getGlobalDataInstance() {
	    if (globalDatas == null) {
	      globalDatas = new GlobalDatas();
	    }

	    return globalDatas;

	  }


}
