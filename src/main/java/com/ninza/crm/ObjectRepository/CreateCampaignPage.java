package com.ninza.crm.ObjectRepository;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;



/**
 * 
 * contains all the create campaign page elements
 * author : Siuli Mandal
 * 
 * 
 **/


public class CreateCampaignPage {

	WebDriver driver;
	public CreateCampaignPage(WebDriver driver) {
		this.driver= driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name="campaignName")
	private WebElement CampaignName;
	
	public WebElement getCampaignName() {
		return CampaignName;
	}
	
	@FindBy(name="targetSize")
	private WebElement targetSize;
	
	public WebElement gettargetSize() {
		return targetSize;
	}
	
	@FindBy(name="campaignStatus")
	private WebElement campaignStatus;
	
	public WebElement getcampaignStatus() {
		return campaignStatus;
	}
	
	
	@FindBy(name="expectedCloseDate")
	private WebElement expectedCloseDate;
	
	public WebElement getexpectedCloseDate() {
		return expectedCloseDate;
	}
	
	
	
	@FindBy(xpath = "//button[text()='Create Campaign']")
	private WebElement CreateCampaignBtn;
	
	public WebElement getCreateCampaignBtn() {
		return CreateCampaignBtn;
	}
	
	
	
}
