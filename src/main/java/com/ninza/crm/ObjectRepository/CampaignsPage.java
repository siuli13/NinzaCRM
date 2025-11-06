package com.ninza.crm.ObjectRepository;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * 
 * contains all the campaign page elements 
 * author : Siuli Mandal
 * 
 * 
 **/

public class CampaignsPage {
	WebDriver driver;

	public CampaignsPage(WebDriver driver) {
		this.driver = driver; // This is a constructor that initializes the class. It takes the WebDriver object from test class
		PageFactory.initElements(driver, this); //initializes all elements annotated with @FindBy in this class.
	}

	@FindBy(xpath = "//span[text()='Create Campaign']")
	private WebElement CreateCampaign;

	public WebElement getCreateCampaign() {
		return CreateCampaign;
	}

}
