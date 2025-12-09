package Genericlabaries;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;


import com.comcast.crm.ObjectRepositoryUtlity.DemoDashBoardLoginPage;
import com.comcast.crm.ObjectRepositoryUtlity.LoginPage;


public class BaseClass {
	ChromeOptions options;
	
	public WebDriver driver;
	public WebdriverUtility webUtil;
	public DemoDashBoardLoginPage Login;
	public DashboardReusableMethod reuable ;

	@BeforeClass
	public void brower() throws IOException {
	    reuable = new DashboardReusableMethod(driver);
	    String browser = reuable.Browser();
	    
	    System.out.println("Browser from config: " + browser);  // Debug

	    if (browser.equalsIgnoreCase("chrome")) {
	        options = new ChromeOptions();
	        options.addArguments("disable-notifications");
	        driver = new ChromeDriver(options);
	    } else if (browser.equalsIgnoreCase("firefox")) {
	        driver = new FirefoxDriver();
	    } else if (browser.equalsIgnoreCase("edge")) {
	        driver = new EdgeDriver();
	    } else {
	        throw new RuntimeException("Unsupported browser: " + browser);
	    }

	    System.out.println("Driver initialized: " + driver); // Debug
	}


	@BeforeMethod
	public void loginPage() throws InterruptedException, IOException {
	    try {
	        webUtil = new WebdriverUtility();
	        reuable = new DashboardReusableMethod(driver);
	        Login = new DemoDashBoardLoginPage(driver);

	        String URL = reuable.url();
	        String EmailID = reuable.EmailId();
	        String Password = reuable.Password();

	        System.out.println("Logging in with URL: " + URL);

	        Login.logintoapp(URL);
	        Login.dashlogin(EmailID, Password);

	        WebElement action = Login.getAction();
	        webUtil.scrolltoElement(driver, action);
	        action.click();

	        System.out.println("Login successful");
	    } catch (Exception e) {
	        System.out.println("Login setup failed: " + e.getMessage());
	        throw e;  // Re-throw to fail test if needed
	    }
	}

	@AfterMethod
	public void logout() {
	
		LoginPage Logout=new LoginPage(driver);
		Logout.getLogoutMenu().click();
		Logout.getLogout().click();
		
	}
	@AfterClass
	public void closeBrowser() {
		
		
		if (driver != null) { driver.quit(); }
		 
		System.out.println("Browser closed");
	}
}