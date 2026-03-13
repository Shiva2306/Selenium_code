package day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Partiallinktext {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver(); //Launch the browser
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login"); //Launch the application
		
		driver.manage().window().maximize(); //Maximize the browser window
		
		Thread.sleep(5000);
		
		driver.findElement(By.partialLinkText("Password")).click();
		
		//our link text is forgotten password
		//If there is any other link with text - remember password
		//& we use partial link text & enter password, driver will choose the first element
		
		Thread.sleep(5000);
		
		driver.close();

	}

}
