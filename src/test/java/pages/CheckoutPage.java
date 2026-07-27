package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BasePage;

public class CheckoutPage extends BasePage {

	private By firstName = By.id("first-name");

	private By lastName = By.id("last-name");

	private By postalCode = By.id("postal-code");
	

	private By continueButton = By.id("continue");

	private By finishButton = By.id("finish");

	public CheckoutPage(WebDriver driver) {
		super(driver);
	}

//	public void enterCustomerInformation(String firstNameValue, String lastNameValue, String postalCodeValue) {
//
//		type(firstName, firstNameValue);
//
//		type(lastName, lastNameValue);
//
//		type(postalCode, postalCodeValue);
//	}
	
	public void enterCustomerInformation(String firstNameValue, String lastNameValue, String postalCodeValue) {

	    type(firstName, firstNameValue);

	    type(lastName, lastNameValue);

	    type(postalCode, postalCodeValue);


	    System.out.println("First Name: "
	            + driver.findElement(firstName).getAttribute("value"));

	    System.out.println("Last Name: "
	            + driver.findElement(lastName).getAttribute("value"));

	    System.out.println("Postal Code: "
	            + driver.findElement(postalCode).getAttribute("value"));
	}

//	public OrderConfirmationPage completeOrder() {
//
//		click(continueButton);
//
//		click(finishButton);
//
//		return new OrderConfirmationPage(driver);
//	}
	public OrderConfirmationPage completeOrder() {

	    click(continueButton);

	    waitUtils.waitForUrlContains("checkout-step-two");

	    logger.info("Checkout overview page loaded");

	    click(finishButton);

	    waitUtils.waitForUrlContains("checkout-complete");

	    logger.info("Order completed successfully");

	    return new OrderConfirmationPage(driver);
	}
}
