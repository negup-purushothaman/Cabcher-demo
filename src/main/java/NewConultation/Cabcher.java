package NewConultation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Cabcher {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.cabcher.com/dashboard/login");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@id=\"btnCredentials\"]")).click();
		driver.findElement(By.xpath("//input[@name=\"txtAdminEmail\"]")).sendKeys("test.customer@cabcher.com");
		driver.findElement(By.xpath("//input[@name=\"txtPassword\"]")).sendKeys("a123456b");
		Thread.sleep(1000);
		Actions act = new Actions(driver);
		WebElement login = driver.findElement(By.xpath("//input[@type=\"submit\"]"));
		act.scrollToElement(login).perform();
		login.click();
		

	}

}
