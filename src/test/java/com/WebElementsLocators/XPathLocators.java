package com.WebElementsLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class XPathLocators {
	static WebDriver driver;
	
	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		String url_id="https://demo.guru99.com/test/selenium-xpath.html";
		driver.get(url_id);
		driver.manage().window().maximize();
		//xpath absolu
		String xpathAbsolu ="html/body/div/div[1]/div/h4/b";
		WebElement tableText1 = driver.findElement(By.xpath(xpathAbsolu));
		String tableTexte1Afficher = tableText1.getText();
		System.out.println(tableTexte1Afficher);
		
		//xpath relatif
		String xpathRelatif ="//div[@class=\"featured-box cloumnsize1\"]//h4[1]//b[1]";
		WebElement tableText2 = driver.findElement(By.xpath(xpathRelatif));
		String tableTexte2Afficher = tableText2.getText();
		System.out.println(tableTexte2Afficher);

}
	}
