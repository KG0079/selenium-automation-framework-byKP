package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.CheckoutPage;
import pages.InventoryPage;
import pages.LoginPage;
import pages.OrderConfirmationPage;

public class CheckoutTest extends BaseTest {

	@Test(groups="regression")
	public void completeCheckoutTest() {

		LoginPage loginPage = new LoginPage(driver);

		loginPage.login("standard_user", "secret_sauce");

		InventoryPage inventoryPage = new InventoryPage(driver);
		inventoryPage.addBackPackToCart();

		CartPage cartPage = inventoryPage.openCart();

		CheckoutPage checkoutPage = cartPage.clickCheckout();

		checkoutPage.enterCustomerInformation("karma", "Paljor", "12345");

		OrderConfirmationPage confirmationpage = checkoutPage.completeOrder();

		Assert.assertEquals(confirmationpage.getConfirmationMessage(), "Thank you for your order!");

	}

}
