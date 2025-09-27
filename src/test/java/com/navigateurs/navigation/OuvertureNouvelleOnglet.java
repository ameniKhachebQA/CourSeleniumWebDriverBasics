package com.navigateurs.navigation;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class OuvertureNouvelleOnglet {

	static WebDriver driver;

	public static void main(String[] args) {
		WebDriverManager.chromiumdriver().setup();
		driver = new ChromeDriver();

		driver.get("https://www.google.tn/?hl=fr");
		// obtenir l'identifianrt de l'onget principal
		String mainWindow = driver.getWindowHandle();
		System.out.println(mainWindow);
		// ouvrir un nouvel onglet bing
		driver.switchTo().newWindow(WindowType.TAB);
		driver.navigate().to("https://www.bing.com/");
		String secondWindow = driver.getWindowHandle();
		System.out.println(secondWindow);

		driver.switchTo().newWindow(WindowType.TAB);
		driver.navigate().to("https://www.youtube.com/");
		String thirdWindow = driver.getWindowHandle();
		System.out.println(thirdWindow);
		String forthWindow = driver.getTitle();
		System.out.println(forthWindow);
		String url1 = driver.getCurrentUrl();
		System.out.println(url1);
		// declarer une variable de type set qui est une collection de variables(unique)
		// non dupliquer, ensuite récuperer tous les identifiants des windows ouverts
		Set<String> allWindows = driver.getWindowHandles();
		for (String windowHandle : allWindows) {
			driver.switchTo().window(windowHandle);
			System.out.println("titre de l'onglet " + driver.getTitle());
		}
		// fermer tous les onglet sauf que l'onglet main
		for (String windowHandle : allWindows) {
			if (!windowHandle.equals(mainWindow)) {
				driver.switchTo().window(windowHandle);
				driver.close();
			}
		}
		driver.switchTo().window(mainWindow);
		String dernierOnglet = driver.getTitle();
		System.out.println(dernierOnglet);

	}

}
