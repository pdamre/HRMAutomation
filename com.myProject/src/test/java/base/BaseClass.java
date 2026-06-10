package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;
import utils.ReadConfig;

public class BaseClass {

	public WebDriver driver;
	public ReadConfig rec;

	@BeforeMethod
	public void setup() throws Exception {

		rec = new ReadConfig();

		// launch browser
		if (rec.getBrowser().equalsIgnoreCase("chrome")) {

			WebDriverManager.chromedriver().setup();

			driver = new ChromeDriver();
		}

		driver.manage().window().maximize();

		driver.get(rec.getUrl());
	}

	@AfterMethod
	public void tearDown() {

		driver.quit();
	}
}
