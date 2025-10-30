package Pages;

import org.openqa.selenium.By;

public class MoneyControlPage {

	
	
	public By clickOnContinueToWebsite = By.xpath("//a[text()='moneycontrol.com']");
	public By tableTitle = By.xpath("//h2/a[text()='Commodities']");
	public By table = By.xpath("//h2/a[text()='Commodities']/ancestor::div[@class='bxcom']/div[@class='tab-content']/div/table");
}
