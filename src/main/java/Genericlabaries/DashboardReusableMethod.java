package Genericlabaries;


import org.openqa.selenium.WebDriver;

import org.openqa.selenium.support.PageFactory;



public class DashboardReusableMethod  {

	public WebDriver driver;

	public DashboardReusableMethod(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public String Browser() {
		String Browser = "chrome";
         return Browser;
	}

	public String url() {
		String Url = "https://cabcher-dev.negup.com/dashboard/login";
		return Url;
	}

	public String EmailId() {
		String EmailId = "test.customer@cabcher.com";
		return EmailId;
	}

	public String Password() {
		String Password = "a123456b";
		return Password;
	}
	
}

