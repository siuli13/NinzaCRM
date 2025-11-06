package com.ninza.crm.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * 
 * contains all the create product page elements
 * author : Siuli Mandal
 * 
 * 
 **/


public class CreateProductPage {

	WebDriver driver;
	public CreateProductPage(WebDriver driver) {
		this.driver= driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name="productId")
	private WebElement ProductId;
	
	public WebElement getProductId() {
		return ProductId;
	}
	
	@FindBy(name="productName")
	private WebElement ProductName;
	
	public WebElement getProductName() {
		return ProductName;
	}
	
	@FindBy(name="quantity")
	private WebElement quantity;
	
	public WebElement getquantity() {
		return quantity;
	}
	
	@FindBy(name="price")
	private WebElement price;
	
	public WebElement getprice() {
		return price;
	}
	
	@FindBy(name="productCategory")
	private WebElement productCategory;
	
	public WebElement getproductCategory() {
		return productCategory;
	}
	@FindBy(name="vendorId")
	private WebElement vendorId;
	
	public WebElement getvendorId() {
		return vendorId;
	}
	
	@FindBy(xpath = "//button [text()='Add']")
	private WebElement add;
	
	public WebElement getadd() {
		return add;
	}
	
}
