package com.crmNinza.productTest;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.Assert;
import java.io.IOException;

import org.testng.Reporter;

import com.ninza.crm.BaseClassUtility.BaseClass;
import com.ninza.crm.Generic.FileUtility.ExcelFileUtility;
import com.ninza.crm.Generic.JavaUtility.JavaUtility;
import com.ninza.crm.Generic.webDriverUtility.WebDriverUtility;
import com.ninza.crm.ObjectRepository.CreateProductPage;
import com.ninza.crm.ObjectRepository.HomePage;
import com.ninza.crm.ObjectRepository.ProductsPage;

@Listeners(com.ninza.crm.listenersUtility.ListenersImplementationClass.class)
public class CreateProductTest extends BaseClass {

	ExcelFileUtility eUtil = new ExcelFileUtility();
	JavaUtility jUtil = new JavaUtility();
	WebDriverUtility wUtil = new WebDriverUtility();

	@Test(groups = "regressionTest")

	/**
	 * 
	 * This test method creates a new product with mandatory details. It reads
	 * product data from an Excel sheet, generates a unique name, fills required
	 * fields, selects dropdown values, and verifies the success toast message after
	 * creation.
	 *
	 * @throws IOException if Excel file reading fails
	 * 
	 * scenario : login=> navigate to product => navigate to add product => create product() => verify
	 * 
	 **/

	public void createProductTest() throws IOException {
		HomePage hp = new HomePage(driver);
		hp = new HomePage(driver);
		hp.getProducts().click();

		ProductsPage pp = new ProductsPage(driver);
		pp.getCreateProduct().click();

		String productName = eUtil.toReadDataFromExcelFile("Products", 1, 0);
		String quantityTF = eUtil.toReadDataFromExcelFile("Products", 1, 1);
		String price = eUtil.toReadDataFromExcelFile("Products", 1, 2);
		int randomNum = jUtil.generateRandomNumber();
		String uniqueProductName = productName + "_" + randomNum;
		CreateProductPage cpp = new CreateProductPage(driver);
		cpp.getProductName().sendKeys(uniqueProductName);
		cpp.getquantity().clear();
		cpp.getquantity().sendKeys(quantityTF);
		cpp.getprice().clear();
		cpp.getprice().sendKeys(price);
		wUtil.selectOptionByText(cpp.getproductCategory(), "Furniture");
		wUtil.selectOptionByText(cpp.getvendorId(), "Vendor_66486 - (Electronics)");

		cpp.getadd().click();

		wUtil.waitForElementToBeVisible(driver, hp.getToastMessage());
		String actualText = hp.getToastMessage().getText();
		Assert.assertTrue(actualText.contains("Successfully Added"));
		Reporter.log("Product created successfully: " + uniqueProductName, true);
		hp.gettoastCross().click();

	}
}
