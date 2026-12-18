package com.cs.Driver;

import static com.cs.ReadPropertyFile.ReadPropertyFile.prop;

import org.openqa.selenium.WebDriver;

import com.cs.DriverFactory.DriverFactory;
import com.cs.DriverManager.DriverManager;

public class Driver {

	static WebDriver driver;

	static public WebDriver initDriver() {
		String br = prop.getProperty("browser");

		if (DriverManager.getDriver() == null) {
			driver = DriverFactory.getDriver(br);
			DriverManager.setDriver(driver);
		}

		DriverManager.getDriver().get(prop.getProperty("url"));
		boolean maxWindow = Boolean.parseBoolean(prop.getProperty("windowMax"));
		System.out.println("maxWindow : " + maxWindow);
		if (maxWindow)
			DriverManager.getDriver().manage().window().maximize();

		return DriverManager.getDriver();
	}

	static public void quitBrowser() {
		if (DriverManager.getDriver() != null) {
			DriverManager.getDriver().quit();
			DriverManager.setDriver(null);
		}
	}
}
