package com.omrbranch.utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import com.omrbranch.constants.ConfigKeys;

public class ConfigManager {
	 private static Properties properties;

	    private ConfigManager() {
	    }

	    public static String getProjectRootPath() {
	        return System.getProperty("user.dir");
	    }

	    // Auto load (No need to call manually)
	    static {
	        try {
	            properties = new Properties();
	            FileInputStream fis = new FileInputStream(
	                    getProjectRootPath() + "\\src\\test\\resources\\config\\Config.properties"
	            );
	            properties.load(fis);
	        } catch (IOException e) {
	            throw new RuntimeException("Failed to load Config.properties", e);
	        }
	    }

	    // Generic method
	    public static String getConfigValue(String key) {
	        return properties.getProperty(key);
	    }

	    // ===============================
	    // Reusable Helper Methods
	    // ===============================

	    public static String getEnvironment() {
	        return getConfigValue(ConfigKeys.ENVIRONMENT);
	    }

	    public static String getBaseUrl() {
	        String env = getEnvironment().toLowerCase();
	        return getConfigValue(env + "_url");
	    }

	    public static String getUsername() {
	        return getConfigValue(ConfigKeys.USERNAME);
	    }

	    public static String getPassword() {
	        return getConfigValue(ConfigKeys.PASSWORD);
	    }
	}

