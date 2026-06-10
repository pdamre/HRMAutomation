package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.WebDriverUtility;

public class LoginPage {

	
	WebDriver driver;
	WebDriverUtility driverUtility;
    
	@FindBy(xpath = "//input[@placeholder='Username']")
	WebElement username;

	@FindBy(xpath = "//input[@placeholder='Password']")
	WebElement password;

	@FindBy(xpath = "//button[@type='submit']")
	WebElement submit;
	
	@FindBy(xpath = "//p[text()='AdminAuto User']")
	WebElement viewUser;
   
	// Constructor
	public LoginPage(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
		driverUtility = new WebDriverUtility();
	}
   
	public void hRMLogIn(String userName, String passWord) throws InterruptedException {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driverUtility.enterText(username, userName);
        driverUtility.enterText(password, passWord);
        driverUtility.click(submit);
        Thread.sleep(5000);
    }
	
	public boolean confirmUser() {
		 
		return viewUser.isDisplayed();
	}
}
