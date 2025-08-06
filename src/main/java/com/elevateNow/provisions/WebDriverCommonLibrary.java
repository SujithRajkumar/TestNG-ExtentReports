package com.elevateNow.provisions;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

public class WebDriverCommonLibrary {
	
	public void exppWait(WebDriver driver,String url){
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.urlToBe(url));
	}
	public  void expWait(WebDriver driver,By value){
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(100));
		wait.until(ExpectedConditions.elementToBeClickable(value));
	}
	public void rightCl(WebDriver driver,WebElement ele) {
		Actions a=new Actions(driver);
		a.contextClick(ele).perform();
	}
	public void lcl (WebDriver driver, WebElement ele)
	{
		Actions a = new Actions(driver);
		a.click(ele).perform();
	}
	public void Assertimp (String app,String Test)
	{
		SoftAssert s = new SoftAssert();
		s.assertEquals(app, Test);
		s.assertAll();
	}
	
	public void Robotimp() throws AWTException
	{
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_SPACE);
	}
	
	public void scroll(WebDriver driver) throws InterruptedException
	{
			JavascriptExecutor js=(JavascriptExecutor)driver;
	 	    js.executeScript("window.scrollBy(0,200)");
	 	    Thread.sleep(3000);
	}

}
