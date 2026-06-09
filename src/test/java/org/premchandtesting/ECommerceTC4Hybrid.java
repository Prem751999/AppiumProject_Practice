package org.premchandtesting;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;

import org.testng.AssertJUnit;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.premchandtesting.pageObjects.android.CartPage;
import org.premchandtesting.pageObjects.android.ProductCatalogPage;
import org.prenchandtesting.testUtils.AndroidBaseTest;

public class ECommerceTC4Hybrid extends AndroidBaseTest {

	
	@Test(dataProvider = "getData")
	public void fillForm(HashMap<String, String> input) throws InterruptedException {
		
		ExtentTest test = extent.createTest("Initial Demo");
		formPage.setNameField(input.get("name"));
		formPage.setGender(input.get("gender"));
		formPage.setCountrySelection(input.get("country"));
		ProductCatalogPage productCatalog = formPage.submitForm();
		productCatalog.addItemToCartByIndex(0);
		productCatalog.addItemToCartByIndex(0);
		CartPage cartPage = productCatalog.goToCartPage();
		double totalSum = cartPage.getProductsSum();
		double displayFormattedSum = cartPage.getTotalAmountDisplayed();
		AssertJUnit.assertEquals(totalSum, displayFormattedSum);
		cartPage.acceptTermsConditions();
		cartPage.SubmitOrder();

//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//		wait.until(ExpectedConditions.attributeContains
//				(driver.findElement(By.id("com.androidsample.generalstore:id/toolbar_title")), "text", "Cart"));
	}
	@BeforeMethod
	public void preSetup() {
		formPage.setActivity();
	}
	
	@DataProvider
	public Object[][] getData() throws IOException {
		List<HashMap<String, String>> data =getJsonData(System.getProperty("user.dir")+"//src//test//java//org//premchandtesting//testData//eCommerce.json");
		return new Object[][] { { data.get(0) },{data.get(1)}};
	}
}
