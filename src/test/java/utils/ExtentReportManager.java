package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {

	private static ExtentReports extent;

	public static ExtentReports getReportInstance() {

		if (extent == null) {
			ExtentSparkReporter reporter = new ExtentSparkReporter("target/extent-report.html");
			extent = new ExtentReports();

			extent.attachReporter(reporter);

			extent.setSystemInfo("Project", "selenium-automation-framework-byKG");

			extent.setSystemInfo("Tester", "KP");

			extent.setSystemInfo("Browser", "Chrome");

		}
		return extent;
	}

}
