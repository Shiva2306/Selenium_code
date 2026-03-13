package day2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locatorsintro {

	public static void main(String[] args) {
		
		
		//Locators - are used to identify web elements
		
		WebDriver driver = new ChromeDriver(); //Launch the browser
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login"); //Launch the application
		
		driver.manage().window().maximize(); //Maximize the browser window
		
		
		
		

	}

}
