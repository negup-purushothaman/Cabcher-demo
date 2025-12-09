package com.comcast.crm.ObjectRepositoryUtlity;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Email {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://mail.missiveapp.com/#inbox/conversations/be57381a-686b-4908-b79c-2606bef2308f");

		driver.manage().window().maximize();
		driver.findElement(By.xpath("//button[contains(@class,\"button button-whit\")]")).click();
		driver.findElement(By.id("login-email")).sendKeys("support@cabcher.com");
		driver.findElement(By.id("login-password")).sendKeys("ays09!G25");
		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();

		
	} 

}
