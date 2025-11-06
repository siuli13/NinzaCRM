package com.ninza.crm.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


/**
 * 
 * contains all the login page elements
 * author : Siuli Mandal
 * 
 * 
**/



public class LoginPage {
	WebDriver driver;
	public LoginPage(WebDriver driver) {
		this.driver = driver; // This is a constructor that initializes the class. It takes the WebDriver object from test class
		PageFactory.initElements(driver, this); //initializes all elements annotated with @FindBy in this class.
	}

	@FindBy(id = "username")
	private WebElement usernameTF;
	
	@FindBy(name = "password")
	private WebElement passwordTF;
	
	@FindBy(xpath = "//button[text()='Sign In']")
	private WebElement SigninBtn;

	public WebElement getUsernameTF() {
		return usernameTF;
	}

	public WebElement getPasswordTF() {
		return passwordTF;
	}

	public WebElement getSigninBtn() {
		return SigninBtn;
	}
	
	/**
	 * login to application based on username, password, url arguments
	 * 
	 * @param url
	 * @param username
	 * @param password
	 * 
	 **/
	
//	public void loginToCRM(String url, String username, String password) {
//		driver.get(url);
//		usernameTF.sendKeys(username);
//		passwordTF.sendKeys(password);
//		SigninBtn.click();
//	}
	
}