package com.comcast.crm.ObjectRepositoryUtlity;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


import Genericlabaries.WebdriverUtility;

public class DemoDashBoardLoginPage extends WebdriverUtility {

	private WebDriver driver;

	public DemoDashBoardLoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this); 
	}
	

	@FindBy(id="txtAdminEmail")
	private WebElement EmailAddress;

	@FindBy(id="txtPassword")
	private WebElement dashboardPassword;

	@FindBy(xpath="//input[@name=\"sbtLogin\"]")
	private WebElement Action;


	public WebElement getAction() {
		return Action;
	}


	public WebElement getPassword() {
		return dashboardPassword;
	}

	WebdriverUtility webuti = new WebdriverUtility();
	
	public void logintoapp(String url) throws InterruptedException {
		webuti.waitForPageToLoad(driver);
		driver.get(url);
		webuti.maximize(driver);

	}
		
	public void dashlogin( String LoginEmailID, String DashboardPassword) throws InterruptedException {
		//getDashboardLogin().click();
		//EmailAddress.click();
		EmailAddress.sendKeys(LoginEmailID);
		dashboardPassword.click();
		dashboardPassword.sendKeys(DashboardPassword);
		
		
	}
}
