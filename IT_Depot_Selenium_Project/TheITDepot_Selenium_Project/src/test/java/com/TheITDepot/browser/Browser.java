package com.TheITDepot.browser;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.TheITDepot.util.ConfigProperties;

public class Browser {

	public WebDriver driver;;

    public WebDriver browser() {
        String browserName = ConfigProperties.getBrowser();
        switch (browserName.toLowerCase()) {
            case "chrome":
                driver = new ChromeDriver();
                break;
            case "edge":
                driver = new EdgeDriver();
                break;
            case "firefox":
                driver = new FirefoxDriver();
                break;
            default:
                throw new IllegalArgumentException("Invalid browser name provided in the configuration file");
        }
        driver.manage().window().maximize();
        driver.get(ConfigProperties.getURL());
        return driver;
    }
}
