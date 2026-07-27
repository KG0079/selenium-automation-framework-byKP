package base;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.WaitUtils;

public class BasePage {

	protected WebDriver driver;
	protected WaitUtils waitUtils;
	protected static final Logger logger = LogManager.getLogger(BasePage.class);

	public BasePage(WebDriver driver) {
		this.driver = driver;
		this.waitUtils = new WaitUtils(driver);
	}

	protected void click(By locator) {
		waitUtils.waitForElementClickable(locator).click();
	}

	protected void type(By locator, String text) {
		waitUtils.waitForElementVisible(locator).sendKeys(text);
	}

	protected String getText(By locator) {
		return waitUtils.waitForElementVisible(locator).getText();
	}

	protected boolean isDisplayed(By locator) {
		return waitUtils.waitForElementVisible(locator).isDisplayed();
	}
}
