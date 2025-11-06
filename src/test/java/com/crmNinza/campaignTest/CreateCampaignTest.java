package com.crmNinza.campaignTest;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.Assert;
import java.io.IOException;

import org.testng.Reporter;

import com.ninza.crm.BaseClassUtility.BaseClass;
import com.ninza.crm.Generic.FileUtility.ExcelFileUtility;
import com.ninza.crm.Generic.JavaUtility.JavaUtility;
import com.ninza.crm.Generic.webDriverUtility.WebDriverUtility;
import com.ninza.crm.ObjectRepository.CampaignsPage;
import com.ninza.crm.ObjectRepository.CreateCampaignPage;
import com.ninza.crm.ObjectRepository.HomePage;


@Listeners(com.ninza.crm.listenersUtility.ListenersImplementationClass.class)
public class CreateCampaignTest extends BaseClass {

	ExcelFileUtility eUtil = new ExcelFileUtility();
	JavaUtility jUtil = new JavaUtility();
	WebDriverUtility wUtil = new WebDriverUtility();

	@Test(groups = "smokeTest")
	
	/**
	 * This test creates a new Campaign by providing only the mandatory details. 
	 * Data is read from an Excel file
	 * successfully created is validated using the toast message.
	 *
	 * @throws IOException if Excel data reading fails
	 * 
	 * scenario : login=> navigate to campaign => navigate to create campaign => create campaign() => verify
	 * 
	 **/

	
	public void createCampaignsWithMandatoryFieldsTest() throws IOException {
		HomePage hp = new HomePage(driver);
		hp.getCampaigns().click();

		CampaignsPage cp = new CampaignsPage(driver);
		cp.getCreateCampaign().click();

		String campaignName = eUtil.toReadDataFromExcelFile("Campaign", 1, 0);
		String quantityTF = eUtil.toReadDataFromExcelFile("Campaign", 1, 1);

		CreateCampaignPage ccp = new CreateCampaignPage(driver);
		ccp.getCampaignName().sendKeys(campaignName);

		ccp.gettargetSize().clear();
		ccp.gettargetSize().sendKeys(quantityTF);

		ccp.getCreateCampaignBtn().click();

		wUtil.waitForElementToBeVisible(driver, hp.getToastMessage());
		String actualText = hp.getToastMessage().getText();
		Assert.assertTrue(actualText.contains(campaignName));
		Reporter.log("Campaign created successfully: " + campaignName, true);
		hp.gettoastCross().click();
	}

	@Test(groups = "regressionTest")
	
	/**
	 * This test creates a new Campaign by providing only the status with mandatory details. 
	 * Data is read from an Excel file
	 * successfully created is validated using the toast message.
	 *
	 * @throws IOException if Excel data reading fails
	 * 
	 * scenario : login=> navigate to campaign => navigate to create campaign => create campaign() => verify
	 * 
	 **/
	
	public void createCampaignWithStatusTest() throws IOException {
		HomePage hp = new HomePage(driver);
		hp = new HomePage(driver);
		hp.getCampaigns().click();

		CampaignsPage cp = new CampaignsPage(driver);
		cp.getCreateCampaign().click();

		String campaignName = eUtil.toReadDataFromExcelFile("Campaign", 1, 0);
		String quantityTF = eUtil.toReadDataFromExcelFile("Campaign", 1, 1);
		String campaignStatus = eUtil.toReadDataFromExcelFile("Campaign", 1, 2);

		CreateCampaignPage ccp = new CreateCampaignPage(driver);
		ccp.getCampaignName().sendKeys(campaignName);
		ccp.getcampaignStatus().sendKeys(campaignStatus);
		ccp.gettargetSize().clear();
		ccp.gettargetSize().sendKeys(quantityTF);

		ccp.getCreateCampaignBtn().click();

		wUtil.waitForElementToBeVisible(driver, hp.getToastMessage());
		String actualText = hp.getToastMessage().getText();
		Assert.assertTrue(actualText.contains(campaignName));
		Reporter.log("Campaign created successfully: " + campaignName, true);
		hp.gettoastCross().click();

	}

	@Test(groups = "smokeTest")
	
	/**
	 * This test creates a new Campaign by providing the status and expected date with mandatory details. 
	 * Data is read from an Excel file
	 * successfully created is validated using the toast message.
	 *
	 * @throws IOException if Excel data reading fails
	 * 
	 * scenario : login=> navigate to campaign => navigate to create campaign => create campaign() => verify
	 * 
	 **/
	
	public void createCampaignWithExpectedDateTest() throws IOException {
		HomePage hp = new HomePage(driver);
		hp = new HomePage(driver);
		hp.getCampaigns().click();

		CampaignsPage cp = new CampaignsPage(driver);
		cp.getCreateCampaign().click();

		String campaignName = eUtil.toReadDataFromExcelFile("Campaign", 1, 0);
		String quantityTF = eUtil.toReadDataFromExcelFile("Campaign", 1, 1);

		CreateCampaignPage ccp = new CreateCampaignPage(driver);
		ccp.getCampaignName().sendKeys(campaignName);

		ccp.gettargetSize().clear();
		ccp.gettargetSize().sendKeys(quantityTF);
		String futureDate = jUtil.generateRequiredDateDDMMYY(7);
		ccp.getexpectedCloseDate().sendKeys(futureDate);
		ccp.getCreateCampaignBtn().click();

		wUtil.waitForElementToBeVisible(driver, hp.getToastMessage());
		String actualText = hp.getToastMessage().getText();
		Assert.assertTrue(actualText.contains(campaignName));
		Reporter.log("Campaign created successfully: " + campaignName, true);
		hp.gettoastCross().click();
	}
}
