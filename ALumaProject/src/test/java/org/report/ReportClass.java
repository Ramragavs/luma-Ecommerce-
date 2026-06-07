package org.report;

import java.io.File;
import java.util.LinkedList;
import java.util.List;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;
public class ReportClass {
	public static void GenerateReport(String json) {
	
		File file = new File("D:\\HASIT WORKSPACE\\ALumaProject\\target");
		
		Configuration con = new Configuration(file, "AlumaProject");
		
		con.addClassifications("Create account", "Valid Credintials");
		con.addClassifications("Ramragav", "Password");
		
		List<String> li = new LinkedList<String>();
		li.add(json);
		
		ReportBuilder report = new ReportBuilder(li, con);
		report.generateReports();
		
	}

}
