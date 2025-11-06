package com.NinzaCRM_Practice;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import com.ninza.crm.Generic.FileUtility.ExcelFileUtility;
import com.ninza.crm.Generic.FileUtility.PropertiesFileUtility;
import com.ninza.crm.Generic.JavaUtility.JavaUtility;
import com.ninza.crm.Generic.webDriverUtility.WebDriverUtility;
import com.ninza.crm.ObjectRepository.CampaignsPage;
import com.ninza.crm.ObjectRepository.CreateCampaignPage;
import com.ninza.crm.ObjectRepository.HomePage;
import com.ninza.crm.ObjectRepository.LoginPage;

public class CreateCampaignWithMandatoryDetails {

	public static void main(String[] args) throws InterruptedException, IOException {

		ChromeOptions options = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		options.setExperimentalOption("prefs", prefs);
		WebDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebDriverUtility wUtil = new WebDriverUtility();
		PropertiesFileUtility pUtil = new PropertiesFileUtility();
		String URL = pUtil.readDataFromPropertiesFile("url");
		String USERNAME = pUtil.readDataFromPropertiesFile("username");
		String PASSWORD = pUtil.readDataFromPropertiesFile("password");

		driver.get(URL);
		Thread.sleep(2000);

		LoginPage lp = new LoginPage(driver);
		lp.getUsernameTF().sendKeys(USERNAME);
		lp.getPasswordTF().sendKeys(PASSWORD);
		lp.getSigninBtn().click();

		Thread.sleep(3000);

		HomePage hp = new HomePage(driver);
		hp.getCampaigns().click();

		CampaignsPage cp = new CampaignsPage(driver);
		cp.getCreateCampaign().click();

		ExcelFileUtility eUtil = new ExcelFileUtility();
		String campName = eUtil.toReadDataFromExcelFile("Campaign", 1, 0);
		String qtyTF = eUtil.toReadDataFromExcelFile("Campaign", 1, 1);
		String campStat = eUtil.toReadDataFromExcelFile("Campaign", 1, 2);

		CreateCampaignPage ccp = new CreateCampaignPage(driver);
		ccp.getCampaignName().sendKeys(campName);
		ccp.getcampaignStatus().sendKeys(campStat);
		ccp.gettargetSize().clear();
		ccp.gettargetSize().sendKeys(qtyTF);
		
		JavaUtility jUtil = new JavaUtility();
		String futureDate = jUtil.generateRequiredDateDDMMYY(7);

		ccp.getexpectedCloseDate().sendKeys(futureDate);

		ccp.getCreateCampaignBtn().click();

		wUtil.waitForElementToBeVisible(driver, hp.getToastMessage());

		String actualText = hp.getToastMessage().getText();
		if (actualText.contains(campName)) {
			System.out.println("Campaign created successfully: PASS");
		} else {
			System.out.println("Campaign creation failed: FAIL");
		}

		driver.quit();
	}
}
