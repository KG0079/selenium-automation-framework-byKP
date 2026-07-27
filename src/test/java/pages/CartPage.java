package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BasePage;

public class CartPage extends BasePage {

	private By checkoutButton = By.id("checkout");

	public CartPage(WebDriver driver) {
		super(driver);
	}

	public CheckoutPage clickCheckout() {

		click(checkoutButton);

		return new CheckoutPage(driver);
	}
}
