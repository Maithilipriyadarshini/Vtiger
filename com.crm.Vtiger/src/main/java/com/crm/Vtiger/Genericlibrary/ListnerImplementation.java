package com.crm.Vtiger.Genericlibrary;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.google.common.io.Files;

public class ListnerImplementation extends Baseclass implements ITestListener{
    public	ExtentReports report;
    public ExtentTest test;
	JavaUtility j= new  JavaUtility();
	
	
	@Override
	public void onTestStart(ITestResult result) {
	String methodname = result.getName();
	test=report.createTest(methodname);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String name = result.getName();
		test.log(Status.PASS, name+"Passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String name = result.getName();
		
		String timestamp = j.getDateAndTime("dd-MM-yyyy hh-mm-ss");
		TakesScreenshot t=(TakesScreenshot)d;
		File src = t.getScreenshotAs(OutputType.FILE);
		File dst = new File("./screenshots/"+name+ timestamp+".png");
		try {
			Files.copy(src, dst);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
	}

	@Override
	public void onTestSkipped(ITestResult result) {
	String name = result.getName();
	test.log(Status.SKIP, name+"Skipped");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override
	public void onStart(ITestContext context) {
	String dateandtime = j.getDateAndTime("dd-MM-yyyy  hh-mm-ss");
		ExtentSparkReporter reporter= new ExtentSparkReporter("./ExtentReports/"+dateandtime+".html");
		reporter.config().setDocumentTitle("Automation Report");
		reporter.config().setReportName("Vtiger Execution report");
		reporter.config().setTheme(Theme.STANDARD);
		
		report= new ExtentReports();
		report.attachReporter(reporter);
		report.setSystemInfo("url","http://localhost:8888");
		report.setSystemInfo("OS","windows");
		report.setSystemInfo("Browser","chrome");
		report.setSystemInfo("Test Engineer","maithili");
	}

	@Override
	public void onFinish(ITestContext context) {
		report.flush();//for printoing the data on report, its mandatory
	}

}
