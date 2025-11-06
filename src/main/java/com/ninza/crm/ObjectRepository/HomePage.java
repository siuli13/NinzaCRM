package com.ninza.crm.ObjectRepository;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


/*
 * 
 * contains all the home page elements
 * author : Siuli Mandal
 * 
 * 
 * */


public class HomePage {
	WebDriver driver;

	public HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[text()='Campaigns']")
	private WebElement Campaigns;

	public WebElement getCampaigns() {
		return Campaigns;
	}

	@FindBy(xpath = "//a[text()='Products']")
	private WebElement Products;

	public WebElement getProducts() {
		return Products;
	}
	
	@FindBy(xpath = "//*[@data-icon='user']")
	private WebElement Profile;

	public WebElement getProfile() {
		return Profile;
	}

	@FindBy(css = "div.Toastify__toast-body")
	private WebElement toastMessage;

	public WebElement getToastMessage() {
		return toastMessage;
	}
	
	
	@FindBy(xpath = "//button[@aria-label='close']")
	private WebElement toastCross;

	public WebElement gettoastCross() {
		return toastCross;
	}
	
	
	@FindBy(xpath = "//div[contains(@class,'dropdown-item logout')]")
	private WebElement logout;

	public WebElement getlogout() {
		return logout;
	}
	
}
