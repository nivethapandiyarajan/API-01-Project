package com.omrbranch.runner;
import org.junit.AfterClass;
import org.junit.runner.RunWith;

import com.omrbranch.report.Reporting;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.CucumberOptions.SnippetType;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.omrbranch.stepdefinition",
        tags = "@Login",
        plugin = {
                "pretty",
                "json:target/output.json",
                "html:target/cucumber-report.html"
        },
        monochrome = true,
        publish = true,
        dryRun = false,
        snippets = SnippetType.CAMELCASE
)
public class TestRunnerClass {
	 @AfterClass
	    public static void afterClass() {
	        Reporting.generateJvmReport(System.getProperty("user.dir") + "/target/output.json");
	    }
	}
	

