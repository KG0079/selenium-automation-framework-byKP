package listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.ScreenShotUtils;

import base.BaseTest;

public class TestListener implements ITestListener {

	@Override
	public void onTestFailure(ITestResult result) {

		Object instance = result.getInstance();

		BaseTest test = (BaseTest) instance;

		String testName = result.getName();

		ScreenShotUtils.takeScreenShot(test.getDriver(), testName);
	}

}
