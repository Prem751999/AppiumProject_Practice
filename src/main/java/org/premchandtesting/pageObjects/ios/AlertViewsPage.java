package org.premchandtesting.pageObjects.ios;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.premchandtesting.utils.IOSActions;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class AlertViewsPage extends IOSActions {
IOSDriver driver;
	
	public AlertViewsPage(IOSDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}

	//locators
	@iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeStaticText[`name == 'Text Entry'`]")
	private WebElement textEntryMenu;
	
	@iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeCell")
	private WebElement textBox;
	
	//@iOSXCUITFindBy(accessibility = "OK")
	@iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeButton[`name == 'OK'`]")
	private WebElement acceptPopup;
	
	@iOSXCUITFindBy(iOSNsPredicate = "type=='XCUIElementTypeStaticText' AND label=='Confirm / Cancel'")
	private WebElement confirmMenuItem;
	
	@iOSXCUITFindBy(iOSNsPredicate = "label BEGINSWITH 'A message'")
	private WebElement confirmmessage;
	
	//@iOSXCUITFindBy(iOSNsPredicate = "name = 'Confirm'")
	@iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeButton[`name == 'Confirm'`]")
	private WebElement submit;

	
	//action items
	public void fillTextLabel(String text) {
		textEntryMenu.click();
		textBox.sendKeys(text);
		acceptPopup.click();
		
	}
	
	public String getConfirmMessage() {
		confirmMenuItem.click();
		return confirmmessage.getText();
		
	}
	
	public void submitConfirm() {
		submit.click();
	}
	
}
