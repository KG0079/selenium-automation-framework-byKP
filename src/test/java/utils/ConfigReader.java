package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

	private static Properties properties;

	static {
		try {

			FileInputStream file = new FileInputStream("src/test/resources/config.properties");
			properties = new Properties();

			properties.load(file);
			file.close();

		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	public static String getProperty(String key) {

		String systemProperty = System.getProperty(key);
		if (systemProperty != null) {
			return systemProperty;
		}
		
		String mavenProperty=System.getProperty("browser");
		if(mavenProperty!=null) {
			return mavenProperty;
		}
		
		
		return properties.getProperty(key);

	}
	
	public static String getBrowser() {
		String browser=System.getProperty("browser");
		
		if(browser!=null) {
			return browser;
		}
		return properties.getProperty("browser");
		
	}

}
