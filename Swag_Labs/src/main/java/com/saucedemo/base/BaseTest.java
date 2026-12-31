
package com.saucedemo.base;
import com.saucedemo.factory.BrowserFactory;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    protected WebDriver driver;
    protected WebDriverWait wait;
    Properties prop;

    @BeforeMethod
    public void setup() throws IOException {
    	
        prop = new Properties();
        try (FileInputStream fis = new FileInputStream(
              Paths.get(System.getProperty("user.dir"), "src", "test", "resources", "config.properties").toFile())) {
            prop.load(fis);
        }
    	
    	String browser = prop.getProperty("browser");
    	String url = prop.getProperty("url");
    	
    	driver = BrowserFactory.createBrowser(browser);
    	
         driver.manage().window().maximize();
        driver.get(url);
        
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }

    @AfterMethod
    public void tearDown() {
		
			driver.quit();
		    }
    
    public void takeScreenshot(String fileName) throws IOException {

        File source = ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.FILE);

        File destination = new File(
                System.getProperty("user.dir")
                + "/screenshots/" + fileName + ".png"
        );

        FileUtils.copyFile(source, destination);
    }
}
