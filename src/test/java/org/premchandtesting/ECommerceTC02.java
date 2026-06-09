package org.premchandtesting;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.prenchandtesting.testUtils.AndroidBaseTest;
import org.testng.annotations.BeforeMethod;
import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.Activity;

public class ECommerceTC02 extends AndroidBaseTest{
	
	@BeforeMethod
	public void preSetup() {
		//screen to main homescreen
		Activity activity = new Activity("com.androidsample.generalstore", "com.androidsample.generalstore.MainActivity");
		//mCurrentFocus=
		//Window{9be0590 u0 com.androidsample.generalstore/com.androidsample.generalstore.MainActivity}
		((JavascriptExecutor) driver).executeScript("mobile: startActivity", ImmutableMap.of(
			    "intent", "com.androidsample.generalstore/com.androidsample.generalstore.SplashActivity"
			));
		
	}
	
	@Test
	public void fillFormErrorCheck() throws InterruptedException {
		//driver.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("Prem Chand");
		//to hide the keyboard if keyboard covered the page
		//driver.hideKeyboard();	
		driver.findElement(By.xpath("//android.widget.RadioButton[@text='Female']")).click();
		driver.findElement(By.xpath("//android.widget.RadioButton[@text='Male']")).click();		
		driver.findElement(By.id("android:id/text1")).click();		
		driver.findElement(AppiumBy.androidUIAutomator
				("new UiScrollable (new UiSelector() ).scrollIntoView(text(\"Bangladesh\"));"));
		driver.findElement(By.xpath("//android.widget.TextView[@text='Bangladesh']")).click();		
		driver.findElement(By.id("com.androidsample.generalstore:id/btnLetsShop")).click();
		
		String toastMessage = driver.findElement(By.xpath("(//android.widget.Toast)[1]")).getDomAttribute("name");
		AssertJUnit.assertEquals(toastMessage, "Please enter your name");
	}
	
	@Test
	public void fillForm_PositiveCheck() throws InterruptedException {
		driver.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("Prem Chand");
		//to hide the keyboard if keyboard covered the page
		driver.hideKeyboard();	
		driver.findElement(By.xpath("//android.widget.RadioButton[@text='Female']")).click();
		driver.findElement(By.xpath("//android.widget.RadioButton[@text='Male']")).click();		
		driver.findElement(By.id("android:id/text1")).click();		
		driver.findElement(AppiumBy.androidUIAutomator
				("new UiScrollable (new UiSelector() ).scrollIntoView(text(\"Bangladesh\"));"));
		driver.findElement(By.xpath("//android.widget.TextView[@text='Bangladesh']")).click();		
		driver.findElement(By.id("com.androidsample.generalstore:id/btnLetsShop")).click();
		
		AssertJUnit.assertTrue(driver.findElements(By.xpath("(//android.widget.Toast)[1]")).size()<1);
	}
}
