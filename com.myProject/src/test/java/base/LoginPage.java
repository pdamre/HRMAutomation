package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.WebDriverUtility;

public class LoginPage {

	WebDriver driver;
	WebDriverUtility driverUtility;
	WebDriverWait wait;

	@FindBy(xpath = "//input[@name='username']")
	WebElement username;

	@FindBy(xpath = "//input[@name='password']")
	WebElement password;

	@FindBy(xpath = "//button[@type='submit']")
	WebElement submit;

	@FindBy(xpath = "//span[text()='Admin']")
	WebElement viewUser;

	// Constructor
	public LoginPage(WebDriver driver) {

		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		PageFactory.initElements(driver, this);
		driverUtility = new WebDriverUtility();

	}

	public HomePage hRMLogIn(String userName, String passWord)   {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driverUtility.enterText(username, userName);
		driverUtility.enterText(password, passWord);
		driverUtility.click(submit);
		wait.until(ExpectedConditions.visibilityOf(viewUser));
	
		return new HomePage(driver);
	}

	public boolean confirmUser() {

		return viewUser.isDisplayed();
	}
}
