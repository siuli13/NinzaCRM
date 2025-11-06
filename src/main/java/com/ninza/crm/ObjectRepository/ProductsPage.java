package com.ninza.crm.ObjectRepository;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;



/**
 * 
 * 
 * contains all the products page elements
 * author : Siuli Mandal
 * 
 * 
**/



public class ProductsPage {

	WebDriver driver;
	public ProductsPage(WebDriver driver) {
		this.driver= driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//span[text()='Add Product']")
	private WebElement CreateProduct;
	
	public WebElement getCreateProduct() {
		return CreateProduct;
	}

}
