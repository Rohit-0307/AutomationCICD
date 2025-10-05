package utils;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import base.BasePage;

public class Listener extends BasePage implements ITestListener{
	
	ExtentReports extent=ExtentReport.getExtentReport();
	ExtentTest test;
	ThreadLocal<ExtentTest> et=new ThreadLocal<ExtentTest>();
	public void onTestStart(ITestResult result) {
	    test=extent.createTest(result.getMethod().getMethodName());
	    et.set(test);
	  }
	
	public void onTestSuccess(ITestResult result) {
	    et.get().log(Status.PASS,"Test Ran Successfully");
	  }
	
	public void onTestFailure(ITestResult result) {
		et.get().fail(result.getThrowable());
	    String path=null;
	    try {
			path=takeSnapshot(result.getMethod().getMethodName());
		} catch (Exception e) {
			e.printStackTrace();
		}
	    et.get().addScreenCaptureFromPath(path);
	  }
	
	public void onFinish(ITestContext context) {
	    extent.flush();
	  }
	
}
