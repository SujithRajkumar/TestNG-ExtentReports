package com.elevateNow.generic;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.elevateNow.pom.HomePOM;
import com.elevateNow.pom.SignInPOM;
import com.elevateNow.provisions.WebDriverCommonLibrary;

public class Baseclass {
	public  WebDriver driver; 
	

	public  WebDriver getDriver() {
		return driver;
	}

	@Parameters("browser")
	@BeforeClass
	public void launchBrowser(@Optional("chrome") String browser) throws IOException, InterruptedException
	{
		if(browser.equalsIgnoreCase("chrome"))
		{	
			ChromeOptions options = new ChromeOptions();
			options.addArguments("--disable-application-cache");
			options.addArguments("--disable-offline-load-stale-cache");
			options.addArguments("--disk-cache-size=0");
			driver = new ChromeDriver(options);
			driver.manage().window().maximize();
			Reporter.log("Chrome Browser opened", true);

		}
		else if (browser.equalsIgnoreCase("firefox"))
		{
			driver = new FirefoxDriver();
			driver.manage().window().maximize();
			Reporter.log("Firefox Browser opened", true);

		}
		else if (browser.equalsIgnoreCase("edge"))
		{
			EdgeOptions e = new EdgeOptions();
			e.addArguments("--disable-notifications");
			driver = new EdgeDriver(e);
			driver.manage().window().maximize();
			Reporter.log("Edge Browser opened", true);

		}
	}
	
	
	@BeforeMethod
	public void openURL() throws IOException, InterruptedException
	{
		FileLibrary BM = new FileLibrary();
		String Testlink=BM.propertydata("URL");
		driver.get(Testlink);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
	}
	
	@AfterClass
	public void closeBrowser()
	{
		Reporter.log("Browser Closed", true);
		//driver.quit();
	}
	
}
