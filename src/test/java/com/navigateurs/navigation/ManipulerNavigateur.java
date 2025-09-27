package com.navigateurs.navigation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ManipulerNavigateur {

	public static void main(String[] args) {
		//mettre a jour le chrome pour avoir la derniere version
		WebDriverManager.chromedriver().setup();

		// instancier webDriver
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().window().minimize();
		driver.get("https://www.google.tn/?hl=fr");
		String url1 = driver.getCurrentUrl();
		System.out.println(url1);
		driver.navigate().refresh();
		driver.navigate().to("https://med.tn/");

		String url2 = driver.getCurrentUrl();
		System.out.println(url2);

		driver.navigate().back();
		String url3 = driver.getCurrentUrl();
		System.out.println(url3);

		String pageTitle = driver.getTitle();
		driver.navigate().forward();//pour revenir a la page precedente 

		String url4 = driver.getCurrentUrl();
		System.out.println(url4);

		String actualTitle = driver.getTitle();
		System.out.println(actualTitle);
		
		if (actualTitle.equals("un instan")) {
			
			System.out.println("le titre de la page est correct");
		}
		else {
			System.out.println("le titre est incorrect");
		}
		driver.quit();
		

	}

}
