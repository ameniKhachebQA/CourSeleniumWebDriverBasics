package com.navigateurs.capabilities.options;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BrowserChromeOption {

	static WebDriver driver;

	public static void main(String[] args) {
		// Déclaration d'une variable statique de type WebDriver
		ChromeOptions chromeOptions = new ChromeOptions();
		// Ajouter différentes options pour le navigateur Chrome
		chromeOptions.addArguments("--incognito"); // Ouvrir Chrome en mode incognito (navigation privé)
		// chromeOptions.addArguments("--headless"); // Exécuter Chrome en mode sans
		// tête (sans interface graphique)
		chromeOptions.addArguments("--disable-extensions"); // Désactiver les extensions de Chrome
		chromeOptions.addArguments("--window-size=1920,1080"); // Définir la taille de la fenêtre du navigateur
		chromeOptions.addArguments("--user-agent=Ameni khacheb"); // Définir un agent utilisateur personnalisé
		chromeOptions.addArguments("--lang=fr"); // Définir la langue du navigateur en français
		chromeOptions.addArguments("--disable-popup-blocking"); // activer le blocage des pop-ups
		// Configurer WebDriverManager pour gérer automatiquement le téléchargement et
		// la configuration du pilote Chrome
		WebDriverManager.chromedriver().setup();
		
		//creer une instance de ChromeDriver qui permet de lancer le navigateur
		driver = new ChromeDriver(chromeOptions);
		driver.get("https://www.google.tn/?hl=fr");
		// verifier le titre de la page
		String pageTitle = driver.getTitle();
		System.out.println("le titre de la page est:" + pageTitle);
		driver.quit();
	}

}
