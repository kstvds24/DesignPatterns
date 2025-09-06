package com.design.patterns;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactoryDesignPattern {

	public static WebDriver create() {
		String browser = SingletonDesignPattern_ConfigReader.getInstance().getProperty("browser");
		switch (browser.toLowerCase()) {
		case "chrome":
			return new ChromeDriver();

		case "firefox":
			return new FirefoxDriver();

		default:
			throw new IllegalArgumentException("Wrong  Browser:" + browser);
		}
	}

}
