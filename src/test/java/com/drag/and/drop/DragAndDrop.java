package com.drag.and.drop;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.WebElement;


import io.github.bonigarcia.wdm.WebDriverManager;

public class DragAndDrop {

	static WebDriver driver;
	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.get("http://demo.guru99.com/test/drag_drop.html");
		driver.manage().window().maximize();
		
		//localiser l'element

		WebElement from =driver.findElement(By.xpath("//*[@id='credit2']"));
		WebElement to= driver.findElement(By.xpath("//*[@id='bank']/li"));
		Actions action=new Actions(driver);
		action.dragAndDrop(from, to).build().perform();
		driver.close();
		
		

	}

}
