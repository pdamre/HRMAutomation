package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
    WebDriver driver;
    @FindBy(xpath = "//span[contains(@class,'oxd-text')and text()='Admin']")
    private WebElement adminTab;

    @FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")
    private WebElement enterUsername;

    @FindBy(xpath = "//label[text()='Username']")
    private WebElement usernameLabel;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void clickAdminTab(String text) throws InterruptedException {
        adminTab.click();
        enterUsername.sendKeys(text);
        Thread.sleep(5000);
    }

    public boolean checkUsernameLabel(){
        return usernameLabel.isDisplayed();
        
    }
}
