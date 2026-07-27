package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BasePage;

public class OrderConfirmationPage extends BasePage {

	private By confirmationMessage = By.className("complete-header");

	public OrderConfirmationPage(WebDriver driver) {
		super(driver);
	}

	public String getConfirmationMessage() {
		return getText(confirmationMessage);
	}
}