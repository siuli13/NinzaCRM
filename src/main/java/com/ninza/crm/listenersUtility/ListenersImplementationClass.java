package com.ninza.crm.listenersUtility;


import org.openqa.selenium.OutputType;

import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.ninza.crm.BaseClassUtility.BaseClass;
import com.ninza.crm.Generic.JavaUtility.JavaUtility;



/**
 * 
 * Listener implementation class implements TestNG Listeners to provide custom reporting and logging behavior
 * during the execution of automated test scripts.
 *
 * Responsibilities of Listener
 * - Capture test start, success, failure, skipped events.
 * - Log test execution details into the report.
 * - Take screenshots on test failures for debugging.
 * - Enhance overall test result visibility and analysis.
 *
 * Author: Siuli Mandal
 * 
 **/


public class ListenersImplementationClass implements ITestListener, ISuiteListener {

	public ExtentReports report;
	public ExtentTest test;

	@Override
	public void onStart(ISuite suite) {

		JavaUtility jutil = new JavaUtility();
		String time = jutil.getSystemDateAndTimeForSS();
		ExtentSparkReporter spark = new ExtentSparkReporter("./AdvanceReports/Report_" + time + ".html");

		spark.config().setDocumentTitle("Ninza_CRM");
		spark.config().setReportName("NinzaCRMReport");

		spark.config().setTheme(Theme.STANDARD);

		report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", "Windows 11");
		report.setSystemInfo("Browser", "Chrome");
	}

	@Override
	public void onTestStart(ITestResult result) {
		// every @Test annotated method
		// we need to mention which test case is started thats why we need to write the below code
		String tcName = result.getMethod().getMethodName();
		test = report.createTest(tcName);
		test.log(Status.INFO, "==========Execution of test case " + tcName + " is Started==========");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String tcName = result.getMethod().getMethodName();
		test.log(Status.PASS, "==========Test case " + tcName + " is SUCCESS==========");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		JavaUtility jutil = new JavaUtility();
		String time = jutil.getSystemDateAndTimeForSS();
		String tcName = result.getMethod().getMethodName();
		test = report.createTest(tcName);
		TakesScreenshot tks = (TakesScreenshot) BaseClass.sDriver;
		String temp = tks.getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(temp, tcName + "_" + time);
		test.log(Status.FAIL, "=========Test casem" + tcName + " is FAILURE==========");
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String tcName = result.getMethod().getMethodName();

		test.log(Status.SKIP, "==========Test case" + tcName + " is SKIPPED==========");
	}

	@Override
	public void onFinish(ISuite suite) {
		report.flush();// to do backup flush we will use to save the backup
	}

}
