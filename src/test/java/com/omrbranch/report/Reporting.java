package com.omrbranch.report;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.omrbranch.baseclass.BaseClass;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;

public class Reporting extends BaseClass {
	public static void generateJVMReport(String jsonFileReport) throws FileNotFoundException, IOException {
		
		Configuration configuration=new Configuration(new File(getProjectPath()+ getPropertyFileValue("jvmFilePath")), "OMR Branch Hotel Project");
		
		configuration.addClassifications("BrowserName", "Chrome");
		configuration.addClassifications("Browser Version", "234");
		configuration.addClassifications("OS", "Windows 11");
		configuration.addClassifications("Author", "Manoj");
		
		
		
		List<String> jsonFiles=new ArrayList<>();
		jsonFiles.add(jsonFileReport);
		ReportBuilder builder=new ReportBuilder(jsonFiles, configuration);
		
		
		builder.generateReports();
	}

}
