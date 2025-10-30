package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AmazonPage {
	//private WebDriver driver;

	public By searchbox  = By.id("twotabsearchtextbox");

	public By searchButton = By.id("nav-search-submit-button");
	public By categoryDropdown = By.id("searchDropdownBox");
	public By searchResults = By.xpath("//div[@data-cy='title-recipe']/a/h2/span");
	public By signInButton = By.xpath("//span[text()='Hello, sign in']");
	public By username = By.id("ap_email_login");
	public By password = By.xpath("//input[@name='password']");
	public By continueButton = By.xpath("//input[@class='a-button-input']");	
	
	public By signIn = By.id("signInSubmit");	
	public By user = By.id("nav-link-accountList-nav-line-1");
	public By loginerror = By.xpath("//div[@id='auth-error-message-box']//div[@class='a-alert-content']");
	

}
