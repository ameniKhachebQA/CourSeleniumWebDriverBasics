package com.WebElementsLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CssLocators {
	static WebDriver driver;


	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		String url_id="https://demo.guru99.com/test/facebook.html";
		driver.get(url_id);
		driver.manage().window().maximize();

		String idCssSelector = "input#email";
		WebElement champEmail =driver.findElement(By.cssSelector(idCssSelector));
		champEmail.sendKeys("ameni");
		//className
		//tagName.className, tagName = input className uiInputLabelCheckbox
		String classNameCssSelector ="input.uiInputLabelCheckbox";
		WebElement checkBox= driver.findElement(By.cssSelector(classNameCssSelector));
		checkBox.click();
		//attribute's value
		//tagname [attribut = 'valeur de l'attribut']
		String attributeValueCss ="input [tabindex='2']";
		WebElement champMdp = driver.findElement(By.cssSelector(attributeValueCss));
		champMdp.sendKeys("jeff");
		driver.close();
		
		

	}

}
