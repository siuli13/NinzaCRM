package com.NinzaCRM_Practice;

import java.io.IOException;
import java.text.ParseException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import com.ninza.crm.Generic.FileUtility.ExcelFileUtility;
import com.ninza.crm.Generic.FileUtility.JsonFileUtility;
import com.ninza.crm.Generic.JavaUtility.JavaUtility;
import com.ninza.crm.Generic.webDriverUtility.WebDriverUtility;
import com.ninza.crm.ObjectRepository.CreateProductPage;
import com.ninza.crm.ObjectRepository.HomePage;
import com.ninza.crm.ObjectRepository.LoginPage;
import com.ninza.crm.ObjectRepository.ProductsPage;

public class CreateProductWithMandatoryDetails {

	public static void main(String[] args) throws InterruptedException, IOException, ParseException, org.json.simple.parser.ParseException {

		ChromeOptions options = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		options.setExperimentalOption("prefs", prefs);
		WebDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		JsonFileUtility pUtil = new JsonFileUtility();
		String URL = pUtil.readDataFromJsonFile("url");
		String USERNAME = pUtil.readDataFromJsonFile("username");
		String PASSWORD = pUtil.readDataFromJsonFile("password");

		driver.get(URL);
		Thread.sleep(2000);

		LoginPage lp = new LoginPage(driver);
		lp.getUsernameTF().sendKeys(USERNAME);
		lp.getPasswordTF().sendKeys(PASSWORD);
		lp.getSigninBtn().click();


		HomePage hp = new HomePage(driver);
		hp.getProducts().click();

		ProductsPage pp = new ProductsPage(driver);
		pp.getCreateProduct().click();


		ExcelFileUtility eUtil = new ExcelFileUtility();
		String productName = eUtil.toReadDataFromExcelFile("Products", 1, 0);
		String qtyTF = eUtil.toReadDataFromExcelFile("Products", 1, 1);
		String price = eUtil.toReadDataFromExcelFile("Products", 1, 2);

		JavaUtility jUtil = new JavaUtility();
		int randomNum = jUtil.generateRandomNumber();
		String uniqueProductName = productName + "_" + randomNum;
		CreateProductPage cpp = new CreateProductPage(driver);
		cpp.getProductName().sendKeys(uniqueProductName);
		cpp.getquantity().clear();
		cpp.getquantity().sendKeys(qtyTF);
		cpp.getprice().clear();
		cpp.getprice().sendKeys(price);

		
		WebDriverUtility wUtil = new WebDriverUtility();
		wUtil.selectOptionByText(cpp.getproductCategory(), "Furniture"); 
		wUtil.selectOptionByText(cpp.getvendorId(), "Vendor_66486 - (Electronics)"); 
		
		cpp.getadd().click();
		
		wUtil.waitForElementToBeVisible(driver, hp.getToastMessage());
		
		String actualText = hp.getToastMessage().getText();
		if(actualText.contains(productName)) {
		    System.out.println("Product created successfully: PASS");
		} else {
		    System.out.println("Product creation failed: FAIL");
		}

		driver.quit();
	}
}
