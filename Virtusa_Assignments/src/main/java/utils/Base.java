package utils;

import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chromium.ChromiumDriverCommandExecutor;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.github.bonigarcia.wdm.managers.ChromiumDriverManager;

public class Base {

	public  static WebDriver driver;
	static Properties prop;
	//private static ConfigReader configReader;


	public static WebDriver init_driver() {
		//prop = configReader.readProp();
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\haris\\Downloads\\ANZ_BorrowerEstimation-main\\src\\main\\java\\drivers\\chromedriver.exe");
		//WebDriverManager.chromedriver().setup();
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*");
		driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(120));
	//	driver.get(prop.getProperty("url"));
		return driver;
	}
	

}
