package org.premchandtesting.utils;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import io.appium.java_client.ios.IOSDriver;

public class IOSActions extends AppiumUtils{
	
	IOSDriver driver;
	
	public IOSActions(IOSDriver driver) {
		super();
		this.driver = driver;
	}
	
	public void longPressAction(WebElement ele) {
		Map<String, Object>parms = new HashMap<>();
		parms.put("element", ((RemoteWebElement)ele).getId());
		parms.put("duration", 5);
	}
	
	public void swipeAction(WebElement ele, String direction ) {
		Map<String, Object> parms1 = new HashMap<>();
		parms1.put("direction", "left");
		driver.executeScript("mobile:swipe", parms1);
	}
	
	public void scrollToWebElement(WebElement ele) {
		Map<String, Object> parms = new HashMap<>();
		parms.put("element", ((RemoteWebElement)ele).getId());
		parms.put("direction", "down");
		driver.executeScript("mobile:scroll", parms);
	}
	
}
