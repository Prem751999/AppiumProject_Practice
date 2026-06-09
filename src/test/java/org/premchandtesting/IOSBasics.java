package org.premchandtesting;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.premchandtesting.pageObjects.ios.AlertViewsPage;
import org.prenchandtesting.testUtils.IOSBaseTest;

import io.appium.java_client.AppiumBy;

public class IOSBasics extends IOSBaseTest{
	
	@Test
	public void IOSBasicsTest() {
				
		AlertViewsPage alertViewsPage = homePage.selectAlertViews();
		alertViewsPage.fillTextLabel("prem chand");
		String actualMessage = alertViewsPage.getConfirmMessage();
		AssertJUnit.assertEquals(actualMessage, "A message should be a short, complete sentence.");
		driver.findElement(AppiumBy.accessibilityId("OK")).click();
		//alertViewsPage.submitConfirm();	
	}

}
