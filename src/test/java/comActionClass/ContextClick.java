package comActionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ContextClick {
static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		driver =new ChromeDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		Actions action = new Actions(driver);
		WebElement element1 = driver.findElement(By.xpath("//*[@class='context-menu-one btn btn-neutral']"));
		action.contextClick(element1).build().perform();
		System.out.println("mouna samet osmet !");
		Thread.sleep(3000);
		driver.close();
	}

}
