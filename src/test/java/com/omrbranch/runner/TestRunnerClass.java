package com.omrbranch.runner;
	
import java.io.FileNotFoundException;
import java.io.IOException;

import org.junit.AfterClass;
	import org.junit.runner.RunWith;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.report.Reporting;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.CucumberOptions.SnippetType;




	@RunWith(Cucumber.class)
	@CucumberOptions(tags="@Sanity",snippets = SnippetType.CAMELCASE,dryRun=true,publish=false,stepNotifications=false,monochrome=false,plugin={"pretty","json:target\\Output.json"},glue = "com.omrbranch.stepdefinition" ,features = "src\\test\\resources")
	
	public class TestRunnerClass extends BaseClass {

	@AfterClass
		public static void afterClass() throws FileNotFoundException, IOException {
			Reporting.generateJVMReport(getProjectPath() + getPropertyFileValue("jsonFilePath"));
			
		}
		
		
	}