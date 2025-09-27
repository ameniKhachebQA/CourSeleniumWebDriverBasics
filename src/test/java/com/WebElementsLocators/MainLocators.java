package com.WebElementsLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MainLocators {
	static WebDriver driver;

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		
		//localiser by id
		String url_id="https://www.google.com/";
		
		driver.get(url_id);
		driver.manage().window().maximize();
		WebElement champsDeRechercheGoogle;
		champsDeRechercheGoogle = driver.findElement(By.id("APjFqb"));
		//Ecrire dans un champ
		champsDeRechercheGoogle.sendKeys("asmasliti");
		
		//localiser by name
		String url_name = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
		driver.get(url_name);
		driver.manage().window().maximize();
		WebElement champsDeSaisieUsername1;
		try {
			Thread.sleep(3000);
		}
		catch (InterruptedException e) {
			e.printStackTrace();
		}
		champsDeSaisieUsername1 = driver.findElement(By.name("username"));
		champsDeSaisieUsername1.sendKeys("Admin");
		
		//className
		WebElement forgetpassword;
		forgetpassword =driver.findElement(By.className("orangehrm-login-forgot-header"));
		System.out.println(forgetpassword.getText());
		forgetpassword.click();
		driver.navigate().back();

		
		//localiser by tagname
		WebElement button ;
		button = driver.findElement(By.tagName("button"));
		button.click();
		
		/*localiser by likText(href)
		WebElement linkOrangeHRM1;
		linkOrangeHRM1 = driver.findElement(By.linkText("OrangeHRM, Inc"));
		linkOrangeHRM1.click();*/
	
		//localiser by Partial likText(href)
 				WebElement partialLinkOrangeHRM1;
				partialLinkOrangeHRM1 = driver.findElement(By.partialLinkText("Inc"));
				partialLinkOrangeHRM1.click();
				
	driver.close();
	}
	

}
