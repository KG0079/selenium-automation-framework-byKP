package utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.google.common.io.Files;

public class ScreenShotUtils {

    public static String takeScreenShot(
            WebDriver driver,
            String testName) {

        try {

            TakesScreenshot screenshot =
                    (TakesScreenshot) driver;

            byte[] screenshotBytes =
                    screenshot.getScreenshotAs(OutputType.BYTES);

            String directory =
                    "target/screenshots/";

            File folder =
                    new File(directory);

            if (!folder.exists()) {
                folder.mkdirs();
            }

            String filePath =
                    directory + testName + ".png";

            Path path =
                    Paths.get(filePath);

            Files.write(
                    screenshotBytes,
                    path.toFile()
            );

            return filePath;

        } catch (IOException e) {

            e.printStackTrace();

            return null;
        }
    }
}