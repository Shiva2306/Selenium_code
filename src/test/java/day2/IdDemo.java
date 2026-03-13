package day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IdDemo {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver(); //Launch the browser
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login"); //Launch the application
		
		driver.manage().window().maximize(); //Maximize the browser window
		
		Thread.sleep(5000);
		
		//Locators are also static in nature(static methods)
		
		driver.findElement(By.id("input-email")).sendKeys("abc@gmail.com");
		
		driver.findElement(By.id("input-password")).sendKeys("abc123");
		
		
		
		
		

	}

}
