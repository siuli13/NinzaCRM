package com.ninza.crm.BaseClassUtility;






import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
//import org.testng.annotations.Parameters;

import com.ninza.crm.Generic.FileUtility.PropertiesFileUtility;
import com.ninza.crm.ObjectRepository.HomePage;
import com.ninza.crm.ObjectRepository.LoginPage;


/**
 * BaseClass acts as the parent class for all Test Classes in the Automation Framework.
 * It contains common preconditions and postconditions such as:
 * - Browser initialization
 * - Application launch
 * - Login & Logout operations (if required)
 * - WebDriver configuration (timeouts, window settings, etc.)
 * - Utility class object creation
 *
 * All test classes extend this class to reuse these common methods,
 * it ensures cleaner code, better readability, and easy maintainability.
 *
 * Author: Siuli Mandal
 **/


public class BaseClass {
	public WebDriver driver = null;
	public static WebDriver sDriver; // because of listener we need to use another driver that we can use as sDriver, and we need to make this as static because we need to call it using class
	
	PropertiesFileUtility putil = new PropertiesFileUtility();
	com.ninza.crm.Generic.webDriverUtility.WebDriverUtility wutil = new com.ninza.crm.Generic.webDriverUtility.WebDriverUtility();

	@BeforeSuite(groups = {"smokeTest", "regressionTest"})
	public void configBS() {
		Reporter.log("Established the DB Connectivity", true);
	}

	@AfterSuite(groups = {"smokeTest", "regressionTest"})
	public void configAS() {
		Reporter.log("Closed the DB Connectivity", true);
	}
// if we don't need any pre condition we dont need to use @beforetest and @aftertest
	
	@BeforeTest(groups = {"smokeTest", "regressionTest"})
	public void configBT() {
		Reporter.log("Pre-condition", true);
	}

	@AfterTest(groups = {"smokeTest", "regressionTest"})
	public void configAT() {
		Reporter.log("Post-condition", true);
	}

//	@Parameters("browser")
	
	@BeforeClass(groups = {"smokeTest", "regressionTest"})

//	public void configBC( String browser) throws IOException { (for parallel cross browser execution)
	
	public void configBC() throws IOException {	
//		String BROWSER=browser;
		String BROWSER = putil.readDataFromPropertiesFile("browser");

		if (BROWSER.equalsIgnoreCase("chrome")) {
			ChromeOptions options = new ChromeOptions();
			Map<String, Object> prefs = new HashMap<>();
			prefs.put("profile.password_manager_leak_detection", false);
			options.setExperimentalOption("prefs", prefs);
			driver = new ChromeDriver(options);
		} else if (BROWSER.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		} else if (BROWSER.equalsIgnoreCase("edge")) {
			System.setProperty("webdriver.edge.driver", "msedgedriver.exe");
			driver = new EdgeDriver();
		} else {
			driver = new ChromeDriver();
		}
		sDriver = driver;
		Reporter.log("Successfully launched Browser", true);
	}

	@AfterClass(groups = {"smokeTest", "regressionTest"})
	public void configAC() throws InterruptedException {
		Thread.sleep(3000);
		driver.quit();
		Reporter.log("Successfully closed Browser", true);
	}

	@BeforeMethod(groups = {"smokeTest", "regressionTest"})
	public void configBM() throws IOException {
		driver.manage().window().maximize();
		wutil.waitForPageToLoad(driver);
		String URL = putil.readDataFromPropertiesFile("url");
		driver.get(URL);
		Reporter.log("Navigate to NinzaCRM", true);
		String UNAME = putil.readDataFromPropertiesFile("username");
		String PSWD = putil.readDataFromPropertiesFile("password");
		LoginPage lp = new LoginPage(driver);
		lp.getUsernameTF().sendKeys(UNAME);
		lp.getPasswordTF().sendKeys(PSWD);
		lp.getSigninBtn().click();
		Reporter.log("Successfully logged in", true);

	}

	@AfterMethod(groups = {"smokeTest", "regressionTest"})
	public void configAM() {
		HomePage hp = new HomePage(driver);
		hp.getProfile().click();
		hp.getlogout().click();
		Reporter.log("Successfully logout", true);
	}

}