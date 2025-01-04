package selenium.resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNg {

	public static ExtentReports getReportName() {
	String path=System.getProperty("user.dir") +"//reports//index.html";
	ExtentSparkReporter reporter=new ExtentSparkReporter(path);
	
	reporter.config().setReportName("Web Automation Report");
	reporter.config().setDocumentTitle("Test Results");
	
	ExtentReports extent=new ExtentReports();
	extent.attachReporter(reporter);
	
	//add tester name
	extent.setSystemInfo("Tester", "Rohit Biswas");
	return extent;
}
}
