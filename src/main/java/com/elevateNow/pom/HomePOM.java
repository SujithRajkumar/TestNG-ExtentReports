package com.elevateNow.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePOM {
	
	@FindBy(xpath="//div[normalize-space()='Home']")
	private WebElement homeButton;
	
	@FindBy(xpath="//div[@class='rs-dropdown rs-dropdown-placement-bottom-start']")
	private WebElement patientDropDown;
	
	@FindBy(xpath="//div[normalize-space()='Patient']")
	private WebElement patientButton;
	
	@FindBy(xpath="//div[normalize-space()='Segments']")
	private WebElement segmentsButton;
	
	@FindBy(xpath="//div[normalize-space()='Article']")
	private WebElement articleButton;
	
	@FindBy(xpath="//div[normalize-space()='Team']")
	private WebElement teamButton;
	
	@FindBy(xpath="//div[normalize-space()='Settings']")
	private WebElement settingsButton;
	
	@FindBy(xpath="//div[normalize-space()='Notifications']")
	private WebElement notificationsButton;
	
	@FindBy(xpath="//div[normalize-space()='Orders']")
	private WebElement ordersButton;
	
	By patientButtonBy=By.xpath("//div[normalize-space()='Patient']");

	public WebElement getHomeButton() {
		return homeButton;
	}

	public WebElement getPatientDropDown() {
		return patientDropDown;
	}

	public void setPatientDropDown(WebElement patientDropDown) {
		this.patientDropDown = patientDropDown;
	}

	public WebElement getPatientButton() {
		return patientButton;
	}

	public void setPatientButton(WebElement patientButton) {
		this.patientButton = patientButton;
	}

	public WebElement getSegmentsButton() {
		return segmentsButton;
	}

	public void setSegmentsButton(WebElement segmentsButton) {
		this.segmentsButton = segmentsButton;
	}

	public WebElement getArticleButton() {
		return articleButton;
	}

	public void setArticleButton(WebElement articleButton) {
		this.articleButton = articleButton;
	}

	public WebElement getTeamButton() {
		return teamButton;
	}

	public void setTeamButton(WebElement teamButton) {
		this.teamButton = teamButton;
	}

	public WebElement getSettingsButton() {
		return settingsButton;
	}

	public void setSettingsButton(WebElement settingsButton) {
		this.settingsButton = settingsButton;
	}

	public WebElement getNotificationsButton() {
		return notificationsButton;
	}

	public void setNotificationsButton(WebElement notificationsButton) {
		this.notificationsButton = notificationsButton;
	}

	public WebElement getOrdersButton() {
		return ordersButton;
	}

	public void setOrdersButton(WebElement ordersButton) {
		this.ordersButton = ordersButton;
	}

	public By getPatientButtonBy() {
		return patientButtonBy;
	}

	public void setPatientButtonBy(By patientButtonBy) {
		this.patientButtonBy = patientButtonBy;
	}

	
	public HomePOM(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	
	

}
