package org.prenchandtesting.testUtils;

import org.testng.annotations.BeforeClass;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;
import java.util.Properties;

import org.premchandtesting.pageObjects.ios.HomePage;
import org.premchandtesting.utils.AppiumUtils;
import org.testng.annotations.AfterClass;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class IOSBaseTest extends AppiumUtils{
	
	public IOSDriver driver;
	public AppiumDriverLocalService service;
	public HomePage homePage;
	@BeforeClass
	public void configureAppium() throws URISyntaxException, IOException {
		
		Properties prop = new Properties();
		FileInputStream fis= new FileInputStream(System.getProperty("user.dir")+"//src//main//java//org//premchandtesting//resources//data.properties");
		prop.load(fis);
		String ipAddress = prop.getProperty("ipAddress");
		String port = prop.getProperty("port");
		
		service = startAppiumServer(ipAddress, Integer.parseInt(port));
							
				//to open the 
				XCUITestOptions options = new XCUITestOptions();
				options.setDeviceName("iPhone 17 Pro");
				//app path
				options.setApp(System.getProperty("user.dir")+"//src//test//java//resources//UIKitCatalog.app");
				//options.setApp("/Users/premchand/eclipse-workspace/Appium/src/test/java/resources/TestApp 3.app");
				//set ios version
				options.setPlatformVersion("26.5");
				//Appium-> WebDriver Agent -> IOS app
				options.setWdaLaunchTimeout(Duration.ofSeconds(20));
				
				//to start the driver from our local
				driver = new IOSDriver(service.getUrl(), options);			
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
				homePage = new HomePage(driver);
	}
	
	
	@AfterClass
	public void tearDown() {
		driver.quit();
		service.stop();
	}

}
