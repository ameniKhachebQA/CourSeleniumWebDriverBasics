package com.file.upload.download;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SendKeysMethod {

	static WebDriver driver;
	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();
		driver= new ChromeDriver();
		driver.manage().window().maximize();
driver.get("https://kitchen.applitools.com/ingredients/file-picker");
		
		String filePath = "C:\\Users\\ACER\\Desktop\\scrum-daily-meeting.png";
        driver.findElement(By.id("photo-upload")).sendKeys(filePath);
	}

}
