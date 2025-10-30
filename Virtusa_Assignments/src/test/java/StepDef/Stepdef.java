package StepDef;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import Pages.Demoguru99;
import Pages.AmazonPage;
import Pages.MoneyControlPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import utils.Base;
import utils.ConfigReader;
import utils.ReadExcelData;
import utils.SeleniumCommonMethods;

public class Stepdef {
	WebDriver driver;
	AmazonPage hp = new AmazonPage();
	Demoguru99 dg = new Demoguru99();
	MoneyControlPage mc = new MoneyControlPage();
	Properties prop = new ConfigReader().readProp();
	SeleniumCommonMethods scm;
	HashMap<String, HashMap<String, String>> credentials;

	@Given("user is on {string} home page")
	public void user_is_on_home_page(String url) {
		driver = Base.init_driver();
		driver.get(prop.getProperty(url));
		scm = new SeleniumCommonMethods(driver);
	}

	@And("user searches for laptop")
	public void user_searches_for_laptop() {
		scm.selectDropdown(hp.categoryDropdown, prop.getProperty("categoryDropdown"));
		scm.enterText(hp.searchbox, prop.getProperty("search_word"));
		scm.elementClick(hp.searchButton);
	}

	@Then("user extracts and prints the search results in console")
	public void user_extracts_and_prints_the_search_results_in_console() {
		List<WebElement> result_webElemnts = scm.getWebElements(hp.searchResults);
		for (int i = 0; i < result_webElemnts.size(); i++) {
			String result_Details = scm.getText(result_webElemnts.get(i));
			System.out.println("Results for searched item - " + result_Details);
		}
	}

	@Given("user clicks on login button")
	public void user_clicks_on_login_button() {
		scm.elementClick(hp.signInButton);
	}

	@Given("user enters valid username and password")
	public void user_enters_valid_username_and_password() {
		credentials = new ReadExcelData().readExcelData();
		HashMap<String, String> creds = credentials.get("valid");
		System.out.println(creds);
		creds.forEach((k, v) -> {
			scm.enterText(hp.username, k);
			scm.elementClick(hp.continueButton);
			try {
				scm.waitForSometime();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			scm.enterText(hp.password, v);
			scm.elementClick(hp.signIn);
		});

	}

	@Given("user enters invalid username and password")
	public void user_enters_invalid_username_and_password() {
		credentials = new ReadExcelData().readExcelData();
		HashMap<String, String> creds = credentials.get("invalid");
		creds.forEach((k, v) -> {
			scm.enterText(hp.username, k);
			scm.elementClick(hp.continueButton);
			try {
				scm.waitForSometime();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			scm.enterText(hp.password, v);
			scm.elementClick(hp.signIn);
		});
	}

	@Then("user click on signin button to verify successfull login with user {string}")
	public void user_click_on_signin_button_to_verify_successfull_login(String displayname) {
		Assert.assertTrue(scm.getText(hp.user).contains(displayname));

	}

	@Then("user click on signin button to verify failed login error message {string}")
	public void user_click_on_signin_button_to_verify_failed_login_error_message(String errormessage) {
		assertEquals(scm.getText(hp.loginerror), errormessage);

	}

	@Given("user selects the {string} and {string}")
	public void user_selects_the_and(String triptype, String passengercount) {
		if (prop.get(triptype).toString().equalsIgnoreCase("one way")) {
			scm.elementClick(dg.oneway);
		} else if (prop.get(triptype).toString().equalsIgnoreCase("round trip")) {
			scm.elementClick(dg.roundTrip);
		} else {
			Assert.fail("please select trip type");
		}

		scm.selectDropdown(dg.passenger, prop.get(passengercount).toString());

	}

	@Given("user click on continue button and verifies the message {string}")
	public void user_click_on_continue_button_and_verifies_the_message(String expected_message) {
		scm.elementClick(dg.continueButton);
		if (!scm.getText(dg.message).contains(expected_message)) {
			Assert.fail("Test case is failed");
		} else {
			System.out.println("Test case is passed");
		}

	}

	@Given("user navigates to commodities table and prints")
	public void user_navigates_to_commodities_table_and_prints() {
		scm.clickOnWebElementIfAvailable(mc.clickOnContinueToWebsite);
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(120));

		System.out.println("************ " + scm.getText(mc.tableTitle) + " Table" + " ***************");

		List<WebElement> table = scm.getWebElements(mc.table);

		WebElement thead = table.get(0).findElement(By.tagName("thead"));
		WebElement tbody = table.get(0).findElement(By.tagName("tbody"));

		WebElement tr = thead.findElement(By.tagName("tr"));
		List<WebElement> headers = tr.findElements(By.tagName("th"));

		for (int i = 0; i < headers.size(); i++) {
			if (i != 2) {
				System.out.print(headers.get(i).getText() + "                ");
			}
		}
		List<WebElement> tbodydetails = tbody.findElements(By.tagName("tr"));
		tbodydetails.forEach(WebElement -> {
			System.out.println();

			List<WebElement> bodyvalues = WebElement.findElements(By.tagName("td"));
			WebElement commodity = bodyvalues.get(0).findElement(By.tagName("a"));
			WebElement commodityPrice = bodyvalues.get(1).findElement(By.tagName("b"));
			System.out.print(commodity.getText() + "              " + commodityPrice.getText() + "              "
					+ bodyvalues.get(3).getText() + "              " + bodyvalues.get(4).getText());

		});
		System.out.println();
	}

}
