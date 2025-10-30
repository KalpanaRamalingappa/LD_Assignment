package utils;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SeleniumCommonMethods {

	public WebDriver driver;
	WebDriverWait wait;

	public SeleniumCommonMethods(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	}

	public void enterText(By locator, String text) {
		// driver.findElement(locator).sendKeys(text);
		wait.until(ExpectedConditions.presenceOfElementLocated(locator)).sendKeys(text);
	}

	public void waitForSometime() throws InterruptedException {
		Thread.sleep(10000);
	}

	public void elementClick(By locator) {
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(locator))).click();
	}

	public void selectDropdown(By categoryDropdown, String dropdownvalue) {
		WebElement ele = driver.findElement(categoryDropdown);
		Select select = new Select(ele);
		select.selectByVisibleText(dropdownvalue);

	}

	public void selectDropdownByValue(By categoryDropdown, String dropdownvalue) {
		WebElement ele = driver.findElement(categoryDropdown);
		Select select = new Select(ele);
		select.selectByValue(dropdownvalue);

	}

	public List<WebElement> getWebElements(By searchResults) {
		return driver.findElements(searchResults);
	}

	public String getText(WebElement webElement) {
		return webElement.getText();

	}

	public String getText(By locator) {
		return driver.findElement(locator).getText();
	}

	public void clickOnWebElementIfAvailable(By locator) {
		boolean elementPreset = false;
		try {
			elementPreset = driver.findElement(locator).isDisplayed();
		} catch (Exception e) {

		}
		if(elementPreset == true) {
			driver.findElement(locator).click();
		}
	}
}
