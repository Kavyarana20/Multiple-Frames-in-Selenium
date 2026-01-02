package com.MultipleFrames;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import Library.Reusability;
import Utility.Helper;
public class MultipleFrames {
	public WebDriver driver;
	@Test
	public void Frames() throws Exception {
		driver = Helper.startBrowser("Chrome");
		driver.navigate().to("C:\\SeleniumCompletePrograms\\MultipleFramesinSelenium\\Frames\\frames.html");
		Thread.sleep(5000);
		Reusability.capturedSceenShot(driver, "1. Launch Application");
		int totalnoofframes = driver.findElements(By.tagName("iframe")).size();
		System.out.println("number of frames:" + totalnoofframes);
		driver.switchTo().frame("easyCalculation");
		driver.get("https://www.login.hiox.com/login?referrer=easycalculation.com");
		//driver.manage().window().maximize();
		driver.findElement(By.id("log_email")).sendKeys("9740673180");
		driver.findElement(By.id("log_password")).sendKeys("raghuBN@123");
		driver.findElement(By.xpath("//input[@name='log_submit']")).click();
		Reusability.capturedSceenShot(driver, "2. Launch Application");
		driver.navigate().to("C:\\SeleniumCompletePrograms\\MultipleFramesinSelenium\\Frames\\frames.html");
		Thread.sleep(5000);
		driver.findElement(By.xpath("/html/body/a")).click();
		driver.navigate().to("https://www.selenium.dev/");
		driver.findElement(By.xpath("//span[normalize-space()='Documentation']")).click();
		Thread.sleep(5000);
		driver.navigate().to("C:\\SeleniumCompletePrograms\\MultipleFramesinSelenium\\Frames\\frames.html");
		driver.switchTo().frame("SwagLabs");
		driver.navigate().to("https://www.saucedemo.com/");
		driver.findElement(By.xpath("/html/body")).click();
		Thread.sleep(5000);
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.name("password")).sendKeys("secret-sauce");
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		Reusability.capturedSceenShot(driver, "2. Close Application");
		driver.quit();
	}
}