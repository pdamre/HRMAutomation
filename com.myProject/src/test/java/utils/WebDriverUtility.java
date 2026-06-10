package utils;

import org.openqa.selenium.WebElement;

public class WebDriverUtility {

	public void click(WebElement element) {
		element.click();
	}

	public void enterText(WebElement element, String text) {
		element.clear();
		element.sendKeys(text);
	}

	public String getText(WebElement element) {
		return element.getText();
	}

	public boolean isDisplayed(WebElement element) {
		return element.isDisplayed();
	}

	public boolean isEnabled(WebElement element) {
		return element.isEnabled();
	}

	public boolean isSelected(WebElement element) {
		return element.isSelected();
	}
}
