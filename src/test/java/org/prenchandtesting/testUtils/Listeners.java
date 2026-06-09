package org.prenchandtesting.testUtils;

import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentTest;

public class Listeners implements ITestListener {

	@Override
	public void onTestStart(ITestResult result) {
		ExtentTest test = extent.createTest("Intial Demo");
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		
	}
	
	
}
