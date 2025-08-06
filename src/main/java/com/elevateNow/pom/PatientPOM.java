package com.elevateNow.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PatientPOM {
	
	
	
	@FindBy(xpath="//div[contains(@class,'reusableBtn')]")
	private WebElement addPatientButton;
	
	@FindBy(xpath="//input[@placeholder='Full Name']")
	private WebElement cpName;
	
	@FindBy(xpath="//input[@placeholder='10 Digit Mobile Number']")
	private WebElement cpMobileNumber;
	
	@FindBy(xpath="//input[@placeholder='Email Address']")
	private WebElement cpEmailAddress;
	
	@FindBy(xpath="//div[@class='rs-stack']")
	private WebElement cpSelectGenderDropDown;
	
	@FindBy(xpath="//span[normalize-space()='Male']")
	private WebElement cpMale;
	
	@FindBy(xpath="//span[normalize-space()='Female']")
	private WebElement cpFemale;
	
	@FindBy(xpath="//span[normalize-space()='Other']")
	private WebElement cpOther;
	
	@FindBy(xpath="//input[@placeholder='Residence Address']")
	private WebElement cpResidenceAddress;
	
	@FindBy(xpath="//input[@placeholder='City']")
	private WebElement cpCity;
	
	@FindBy(xpath="//input[@placeholder='State']")
	private WebElement cpState;
	
	@FindBy(xpath="//input[@placeholder='Pincode']")
	private WebElement cpPincode;
	
	@FindBy(xpath="//input[@placeholder='YYYY-MM-DD']")
	private WebElement cpDateOfBirth;
	
	@FindBy(xpath="//div[@class='d-flex align-items-center filterBtn btnParentDiv uploadPhotoBtn']")
	private WebElement cpProfilePhotoUploadButton;
	
	@FindBy(xpath="//div[contains(text(),'Save Details')]")
	private WebElement cpSaveDetailsButton;
	
	@FindBy(xpath="//span[normalize-space()='Patient']")
	private WebElement cpPatientBackButton;
	
	By cpSaveDetailsButtonBy=By.xpath("//div[contains(text(),'Save Details')]") ;
	
	
	
	
	
	
	
	
	
	

	public By getCpSaveDetailsButtonBy() {
		return cpSaveDetailsButtonBy;
	}


	public void setCpSaveDetailsButtonBy(By cpSaveDetailsButtonBy) {
		this.cpSaveDetailsButtonBy = cpSaveDetailsButtonBy;
	}


	public WebElement getCpName() {
		return cpName;
	}


	public void setCpName(String cpName) {
		this.cpName.sendKeys(cpName);
	}


	public WebElement getCpMobileNumber() {
		return cpMobileNumber;
	}


	public void setCpMobileNumber(String cpMobileNumber) {
		this.cpMobileNumber.sendKeys(cpMobileNumber);;
	}


	public WebElement getCpEmailAddress() {
		return cpEmailAddress;
	}


	public void setCpEmailAddress(String cpEmailAddress) {
		this.cpEmailAddress.sendKeys(cpEmailAddress);;
	}


	public WebElement getCpSelectGenderDropDown() {
		return cpSelectGenderDropDown;
	}


	public void setCpSelectGenderDropDown(WebElement cpSelectGenderDropDown) {
		this.cpSelectGenderDropDown = cpSelectGenderDropDown;
	}


	public WebElement getCpMale() {
		return cpMale;
	}


	public void setCpMale(WebElement cpMale) {
		this.cpMale = cpMale;
	}


	public WebElement getCpFemale() {
		return cpFemale;
	}


	public void setCpFemale(WebElement cpFemale) {
		this.cpFemale = cpFemale;
	}


	public WebElement getCpOther() {
		return cpOther;
	}


	public void setCpOther(WebElement cpOther) {
		this.cpOther = cpOther;
	}


	public WebElement getCpResidenceAddress() {
		return cpResidenceAddress;
	}


	public void setCpResidenceAddress(String cpResidenceAddress) {
		this.cpResidenceAddress.sendKeys(cpResidenceAddress);;
	}


	public WebElement getCpCity() {
		return cpCity;
	}


	public void setCpCity(String cpCity) {
		this.cpCity.sendKeys(cpCity);;
	}


	public WebElement getCpState() {
		return cpState;
	}


	public void setCpState(String cpState) {
		this.cpState.sendKeys(cpState);;
	}


	public WebElement getCpPincode() {
		return cpPincode;
	}


	public void setCpPincode(String cpPincode) {
		this.cpPincode.sendKeys(cpPincode);;
	}


	public WebElement getCpDateOfBirth() {
		return cpDateOfBirth;
	}


	public void setCpDateOfBirth(String cpDateOfBirth) {
		this.cpDateOfBirth.sendKeys(cpDateOfBirth);;
	}


	public WebElement getCpProfilePhotoUploadButton() {
		return cpProfilePhotoUploadButton;
	}


	public void setCpProfilePhotoUploadButton(WebElement cpProfilePhotoUploadButton) {
		this.cpProfilePhotoUploadButton = cpProfilePhotoUploadButton;
	}


	public WebElement getCpSaveDetailsButton() {
		return cpSaveDetailsButton;
	}


	public void setCpSaveDetailsButton(WebElement cpSaveDetails) {
		this.cpSaveDetailsButton = cpSaveDetails;
	}


	public WebElement getCpPatientBackButton() {
		return cpPatientBackButton;
	}


	public void setCpPatientBackButton(WebElement cpPatientBackButton) {
		this.cpPatientBackButton = cpPatientBackButton;
	}


	public WebElement getAddPatientButton() {
		return addPatientButton;
	}

	
	public PatientPOM(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
}
