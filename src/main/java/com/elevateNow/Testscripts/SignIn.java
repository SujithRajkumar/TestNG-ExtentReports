package com.elevateNow.Testscripts;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;
import com.elevateNow.generic.Baseclass;
import com.elevateNow.generic.FileLibrary;
import com.elevateNow.pom.HomePOM;
import com.elevateNow.pom.SignInPOM;
import com.elevateNow.provisions.WebDriverCommonLibrary;

@Test
public class SignIn  {
	
	public HomePOM adminSignIn(WebDriver driver) throws IOException, InterruptedException
	{
		SignInPOM signInPOM=new SignInPOM(driver);
		Reporter.log("Sign In Page Launched", true);
		FileLibrary F = new FileLibrary();
		String mobileNumber=F.propertydata("AdLoginMobileNumber");
		String otp=F.propertydata("AdLoginOtp");
		WebDriverCommonLibrary w=new WebDriverCommonLibrary();
		signInPOM.getMobileNumberField().click();
		signInPOM.setMobileNumberField(mobileNumber);
		w.expWait(driver, signInPOM.getSendOtpButtonBy());
		signInPOM.getSendOtpButton().click();
		Thread.sleep(3000);		
		signInPOM.setOtpField(otp);
		w.expWait(driver,signInPOM.getSignInButtonBy());
		signInPOM.getSignInButton().click();
		HomePOM homePOM=new HomePOM(driver);
		Reporter.log("Home Page Launched", true);
		return homePOM;
		
	}
	
	public HomePOM doctorSignIn(WebDriver driver) throws IOException, InterruptedException
	{
		SignInPOM signInPOM=new SignInPOM(driver);
		Reporter.log("Sign In Page Launched", true);
		FileLibrary F = new FileLibrary();
		String mobileNumber=F.propertydata("DocLoginMobileNumber");
		String otp=F.propertydata("DocLoginOtp");
		WebDriverCommonLibrary w=new WebDriverCommonLibrary();
		signInPOM.getMobileNumberField().click();
		signInPOM.setMobileNumberField(mobileNumber);
		w.expWait(driver, signInPOM.getSendOtpButtonBy());
		signInPOM.getSendOtpButton().click();
		Thread.sleep(3000);		
		signInPOM.setOtpField(otp);
		w.expWait(driver,signInPOM.getSignInButtonBy());
		signInPOM.getSignInButton().click();
		HomePOM homePOM=new HomePOM(driver);
		Reporter.log("Home Page Launched", true);
		return homePOM;
	}
	
	public HomePOM healthCoachSignIn(WebDriver driver) throws IOException, InterruptedException
	{
		SignInPOM signInPOM=new SignInPOM(driver);
		Reporter.log("Sign In Page Launched", true);
		FileLibrary F = new FileLibrary();
		String mobileNumber=F.propertydata("HCLoginMobileNumber");
		String otp=F.propertydata("HCLoginOtp");
		WebDriverCommonLibrary w=new WebDriverCommonLibrary();
		signInPOM.getMobileNumberField().click();
		signInPOM.setMobileNumberField(mobileNumber);
		w.expWait(driver, signInPOM.getSendOtpButtonBy());
		signInPOM.getSendOtpButton().click();
		Thread.sleep(3000);		
		signInPOM.setOtpField(otp);
		w.expWait(driver,signInPOM.getSignInButtonBy());
		signInPOM.getSignInButton().click();
		HomePOM homePOM=new HomePOM(driver);
		Reporter.log("Home Page Launched", true);
		return homePOM;
	}
	
	public void signOut(WebDriver driver,WebDriverCommonLibrary w)
	{
		SignInPOM signInPOM=new SignInPOM(driver);
		w.expWait(driver, signInPOM.getProfileIconBy());
		signInPOM.setProfileIcon1().click();
		w.expWait(driver, signInPOM.getSignOutButtonBy());
		signInPOM.getSignOutButton().click();		
	}

}
