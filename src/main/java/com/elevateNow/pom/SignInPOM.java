package com.elevateNow.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SignInPOM {
	
	@FindBy(xpath="//input[@placeholder='Registered Mobile Number']")
	private WebElement mobileNumberField;
	
	@FindBy(xpath="//div[contains(@class,'coreBtn text-white false')]")
	private WebElement sendOtpButton;
	
	@FindBy(xpath="//div[contains(@class,'otp-input-fields')]/input")
	private WebElement otpField;
	
	@FindBy(xpath="//div[contains(text(),'Sign In')]")
	private WebElement signInButton;
	
	@FindBy(xpath="//div[@class='userDp profile-dropdown-menu']")
	private WebElement profileIcon;
	
	@FindBy(xpath="//li[@id='menuitem-:r4:']//div[@class='profilesub_menu']")
	private WebElement signOutButton;
	
	



	By signOutButtonBy=By.xpath("//li[@id='menuitem-:r4:']//div[@class='profilesub_menu']");
	By signInButtonBy=By.xpath("//div[contains(text(),'Sign In')]");
	By sendOtpButtonBy=By.xpath("//div[contains(@class,'coreBtn text-white false')]");
	By mobileNumberFieldBy=By.xpath("//div[contains(@class,'coreBtn text-white false')]");
	By profileIconBy =By.xpath("//button[@id='menubutton-:re:']//img[@role='button']");
	
	
	
	
	public By getProfileIconBy() {
		return profileIconBy;
	}

	public void setProfileIconBy(By profileIconBy) {
		this.profileIconBy = profileIconBy;
	}
	
	
	
	
	public By getSignOutButtonBy() {
		return signOutButtonBy;
	}

	public void setSignOutButtonBy(By signOutButtonBy) {
		this.signOutButtonBy = signOutButtonBy;
	}


	
	public WebElement setProfileIcon1() {
		return profileIcon;
	}

	public void setProfileIcon(WebElement profileIcon) {
		this.profileIcon = profileIcon;
	}

	public WebElement getSignOutButton() {
		return signOutButton;
	}

	public void setSignOutButton(WebElement signOutButton) {
		this.signOutButton = signOutButton;
	}



	
	

	
	public WebElement getMobileNumberField() {
		return mobileNumberField;
	}
	
	public void setMobileNumberField(String mobileNumberField) {
		this.mobileNumberField.sendKeys(mobileNumberField);
	}
	
	public WebElement getSendOtpButton() {
		return sendOtpButton;
	}

	public void setOtpField(String otpField) {
		this.otpField.sendKeys(otpField);
	}

	public WebElement getSignInButton() {
		return signInButton;
	}
	
	public By getSignInButtonBy() {
		return signInButtonBy;
	}
	
	public By getSendOtpButtonBy() {
		return sendOtpButtonBy;
	}
	
	public By getMobileNumberFieldBy() {
		return mobileNumberFieldBy;
	}



	public SignInPOM(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

}
