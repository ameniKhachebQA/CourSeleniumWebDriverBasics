package com.navigateurs.capabilities.options;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BrowserEdgeOption {
	static WebDriver driver;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EdgeOptions edgeOptions = new EdgeOptions();

		edgeOptions.addArguments("--inprivate"); // Ouvrir Edge en mode privé
		// edgeOptions.addArguments("--headless"); // Exécuter Edge en mode sans tête
		// (sans interface graphique)
		edgeOptions.addArguments("--disable-extensions"); // Désactiver les extensions de Edge
		edgeOptions.addArguments("--disable-gpu"); // Désactiver l'accélération GPU (utile en mode sans tête)
		edgeOptions.addArguments("--window-size=1920,1080"); // Définir la taille de la fenêtre du navigateur
		edgeOptions.addArguments("--lang=fr"); // Définir la langue du navigateur en français
		edgeOptions.addArguments("--disable-popup-blocking"); // Désactiver le blocage des pop-ups
		
		
		WebDriverManager.edgedriver().setup();
		//creer une instance de EdgeDriver qui permet de lancer le navigateur
		driver = new EdgeDriver(edgeOptions);
		//ouvrir le navigateur		driver.get("https://www.google.tn/?hl=fr");
		String pageTitle = driver.getTitle();
		System.out.println("le titre de la page est:" + pageTitle);
		driver.quit();

	}

}
