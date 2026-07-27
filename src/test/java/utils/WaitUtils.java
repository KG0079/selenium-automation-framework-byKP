package utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {

	private WebDriverWait wait;
	private WebDriver driver;

	public WaitUtils(WebDriver driver) {

		wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	}

	public WebElement waitForElementVisible(By locator) {

		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

	}

	public WebElement waitForElementClickable(By locator) {

		return wait.until(ExpectedConditions.elementToBeClickable(locator));

	}

	public void waitForUrlContains(String text) {

		wait.until(ExpectedConditions.urlContains(text));
	}

}
