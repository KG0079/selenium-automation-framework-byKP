package base;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import utils.ConfigReader;

public class BaseTest {

    protected WebDriver driver;

    private static final Logger logger =
            LogManager.getLogger(BaseTest.class);


    public WebDriver getDriver() {
        return driver;
    }


    @BeforeMethod
    public void setUp() {

        logger.info("Starting browser");


        String browser = System.getProperty("browser");

        if(browser == null || browser.isEmpty()) {
            browser = ConfigReader.getBrowser();
        }


        DriverManager.createDriver(browser);

        driver = DriverManager.getDriver();


        logger.info("Browser started: " + browser);


        driver.manage().window().maximize();


        String url = ConfigReader.getProperty("url");

        logger.info("Opening URL: " + url);

        driver.get(url);

    }


    @AfterMethod
    public void tearDown() {

        DriverManager.quitDriver();

    }
}