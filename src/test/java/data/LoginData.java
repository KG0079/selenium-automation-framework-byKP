package data;

import org.testng.annotations.DataProvider;

public class LoginData {

	@DataProvider(name = "loginData")

	public Object[][] getLoginData() {

		return new Object[][] { {

				"standard_user", "secret_sauce", true }, { "locked_out_user", "secret_sauce", false },

				{ "wrong_user", "wrong_password", false }

		};

	}
}