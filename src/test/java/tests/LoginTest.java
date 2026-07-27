package tests;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import utils.CsvReader;

@Test(groups = { "smoke", "regression" })
public class LoginTest extends BaseTest {

	// DataProvider
	@DataProvider(name = "loginData")
	public Object[][] loginData() throws IOException {
		return CsvReader.getLoginData();
	}

	// Test method
	@Test(dataProvider = "loginData")
	public void loginTest(String username, String password, String expectedResult) {

		System.out.println("username: " + username);
		System.out.println("expected: " + expectedResult);

		LoginPage loginPage = new LoginPage(driver);

		// Perform login
		loginPage.login(username, password);

		if (expectedResult.equalsIgnoreCase("success")) {

			Assert.assertTrue(
					driver.getCurrentUrl().contains("inventory"),
					"User should be redirected to inventory page"
			);

		} else {

			String errorMessage = loginPage.getErrorMessage();

			Assert.assertTrue(
					errorMessage.length() > 0,
					"Error message should be displayed for invalid login"
			);
		}
	}
}