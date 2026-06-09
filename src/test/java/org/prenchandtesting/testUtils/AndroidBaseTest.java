package org.prenchandtesting.testUtils;

import org.testng.annotations.BeforeClass;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URISyntaxException;
import java.time.Duration;
import java.util.Properties;

import org.premchandtesting.pageObjects.android.FormPage;
import org.premchandtesting.utils.AppiumUtils;
import org.testng.annotations.AfterClass;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;

public class AndroidBaseTest extends AppiumUtils{
	
	public AndroidDriver driver;
	public AppiumDriverLocalService service;
	public FormPage formPage;
	
	@BeforeClass
	public void configureAppium() throws URISyntaxException, IOException {
		Properties prop = new Properties();
		FileInputStream fis= new FileInputStream(System.getProperty("user.dir")+"//src//main//java//org//premchandtesting//resources//data.properties");
		prop.load(fis);
		String ipAddress = prop.getProperty("ipAddress");
		String port = prop.getProperty("port");
		
		
		
		service = startAppiumServer(ipAddress, Integer.parseInt(port));
							
				//to open the android UiAutomator driver
				UiAutomator2Options options = new UiAutomator2Options();
				//setting the emulator
				options.setDeviceName(prop.getProperty("AndroidDeviceName"));
				options.setChromedriverExecutable("/Users/premchand/Downloads/chromedriver-mac-arm64/chromedriver");
				
				//path of the apk
//				options.setApp
//				("//Users//premchand//eclipse-workspace//Appium//src//test//java//resources//ApiDemos-debug.apk");
				//ECommerce App path
				options.setApp
				(System.getProperty("user.dir")+"//src//test//java//resources//General-Store.apk");
				
				//to start the driver from our local
				driver = new AndroidDriver(service.getUrl(), options);
				
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
				formPage = new FormPage(driver);
	}
	
	@AfterClass
	public void tearDown() {
		driver.quit();
		service.stop();
	}

}
