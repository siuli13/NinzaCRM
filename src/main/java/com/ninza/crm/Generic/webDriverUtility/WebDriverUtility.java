package com.ninza.crm.Generic.webDriverUtility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * WebDriverUtility provides common reusable WebDriver actions to handle browser
 * and web elements.
 *
 * Functions of WebDriverUtility: - Manage waits - Handle dropdowns, alerts,
 * frames, windows - Mouse and keyboard actions - Take screenshots
 * 
 * Author: Siuli Mandal
 * 
 **/

public class WebDriverUtility {
	// implicit wait
	public void waitForPageToLoad(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(90));
	}

	// Explicit wait
	public void waitForElementToBeClickable(WebDriver driver, WebElement ele) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(ele));
	}

	// Wait for visibility of element (for toast)
	public void waitForElementToBeVisible(WebDriver driver, WebElement ele) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(ele));
	}

	// Actions classes
	public void moveToElement(WebDriver driver, WebElement ele) {
		Actions act = new Actions(driver);
		act.moveToElement(ele).click().perform();
	}

	// JSE
	public void toScrollWindow(WebDriver driver, WebElement ele) {
		JavascriptExecutor jse = (JavascriptExecutor) driver;  //Typecasting(downcasting) : because executeScript() is not in WebDriver interface, Hence we do downcasting to JavascriptExecutor or TakesScreenshot to access those extra methods.
		jse.executeScript("arguments[0].scrollIntoView(true)", ele);

	}

	// Handling Drop Down
	public void selectOption(WebElement ele, String value) {
		Select sel = new Select(ele); 
		sel.selectByValue(value);
	}

	public void selectOptionByText(WebElement ele, String text) {
		Select sel = new Select(ele);
		sel.selectByVisibleText(text);
	}

	// TKS
	public void takeScreenshotOfWebPage(WebDriver driver, String ssName) throws IOException {
		TakesScreenshot tks = (TakesScreenshot) driver; //Typecasting(downcasting) : because getScreenshotAs() is not in WebDriver interface, Hence we do downcasting to JavascriptExecutor or TakesScreenshot to access those extra methods.
		File src = tks.getScreenshotAs(OutputType.FILE); // capture the screenshot and store it in a temporary file
		File dest = new File("./errorShots/" + ssName + ".png"); //create permanent location
		FileHandler.copy(src, dest); // copy the screenshot from temporary to permanent location
	}

    //	Parent and child window handle
	public void switchToChildWindow(WebDriver driver) {
		String parentID = driver.getWindowHandle();  //Gets the current window ID
		Set<String> allID = driver.getWindowHandles();  //Gets all open window IDs
		allID.remove(parentID);  //Removes the parent window ID from the set — now only child window(s) remain
		for (String id : allID) {  //Loops through the remaining window IDs
			if (!id.equals(parentID)) { 
				driver.switchTo().window(id);  //Switches control to the child window
				break;  //stops after switching to the first child window (in case multiple are open).
			}
		}
	}

	public void switchToParentWindow(String parentID, WebDriver driver) {
		driver.switchTo().window(parentID);  //Uses the stored parentID (captured earlier) to return Selenium’s focus to the main/original window
	}
}
