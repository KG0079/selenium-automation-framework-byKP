package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BasePage;

public class LoginPage extends BasePage {

	private By username = By.id("user-name");
	private By password = By.id("password");
	private By loginButton = By.id("login-button");
	private By errorMessage = By.cssSelector("[data-test='error']");

	public LoginPage(WebDriver driver) {
		super(driver);
	}

	public void enterUsername(String usernameValue) {
		logger.info("Entering username");

		type(username, usernameValue);
	}

	public void enterPassword(String passwordValue) {
		logger.info("Entering password");

		type(password, passwordValue);

	}

	public void clickLogin() {

		logger.info("clicking login button");
		click(loginButton);
	}

	public InventoryPage login(String usernameValue, String passwordValue) {

		enterUsername(usernameValue);
		enterPassword(passwordValue);
		clickLogin();

		return new InventoryPage(driver);
	}

	public String getErrorMessage() {
		return getText(errorMessage);
	}
}