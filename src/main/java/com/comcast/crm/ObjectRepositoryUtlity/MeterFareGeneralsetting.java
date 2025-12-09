package com.comcast.crm.ObjectRepositoryUtlity;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MeterFareGeneralsetting {

	

	WebDriver driver;

	public MeterFareGeneralsetting(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	

	@FindBy(xpath="//span[@class=\"float-end pricing-settings\"]")
	private WebElement Settings;
	
	
	

	 //saloon car 
	
	public WebElement getSettings() {
		return Settings;
	}

	public WebElement getBase1() {
		return Base7;
	}

	public WebElement getMinimum1() {
		return Minimum7;
	}

	public WebElement getMinitue1() {
		return Minitue7;
	}

	public WebElement getWaiting1() {
		return waiting7;
	}



	@FindBy(id="base_7")
	private WebElement Base7;
	
	@FindBy(id="minimum_7")
	private WebElement Minimum7;
	
	@FindBy(id="minute_7")
	private WebElement Minitue7;
	
	@FindBy(id="waiting_7")
	private WebElement waiting7;
	
	// Executive
	
	
	@FindBy(id="base_2")
	private WebElement Base2;
	
	@FindBy(id="minimum_2")
	private WebElement Minimum2;
	
	@FindBy(id="minute_2")
	private WebElement Minitue2;
	
	@FindBy(id="waiting_2")
	private WebElement waiting2;

	public WebElement getBase2() {
		return Base2;
	}

	public WebElement getMinimum2() {
		return Minimum2;
	}

	public WebElement getMinitue2() {
		return Minitue2;
	}

	public WebElement getWaiting2() {
		return waiting2;
	}
	
	
	// MPV CAR 
	@FindBy(id="base_3")
	private WebElement Base3;
	
	@FindBy(id="minimum_3")
	private WebElement Minimum3;
	
	@FindBy(id="minute_3")
	private WebElement Minitue3;
	
	@FindBy(id="waiting_3")
	private WebElement waiting3;

	public WebElement getBase3() {
		return Base3;
	}

	public WebElement getMinimum3() {
		return Minimum3;
	}

	public WebElement getMinitue3() {
		return Minitue3;
	}

	public WebElement getWaiting3() {
		return waiting3;
	}
	// 8 Seater
	
	
	@FindBy(id="base_4")
	private WebElement Base4;
	
	@FindBy(id="minimum_4")
	private WebElement Minimum4;
	
	@FindBy(id="minute_4")
	private WebElement Minitue4;
	
	@FindBy(id="waiting_4")
	private WebElement waiting4;

	public WebElement getBase4() {
		return Base4;
	}

	public WebElement getMinimum4() {
		return Minimum4;
	}

	public WebElement getMinitue4() {
		return Minitue4;
	}

	public WebElement getWaiting4() {
		return waiting4;
	}
	
	@FindBy(id="btnUpdateSettings")
	private WebElement upadtegeneral;

	public WebElement getUpadtegeneral() {
		return upadtegeneral;
	}

	
	
	
}
