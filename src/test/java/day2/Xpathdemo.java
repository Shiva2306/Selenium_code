package day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpathdemo {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver(); //Launch the browser
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login"); //Launch the application
		
		driver.manage().window().maximize(); //Maximize the browser window
		
		Thread.sleep(5000);
		
		//Xpath - Absolute & Relative Xpath
		
		//Syntax - //tagname[@attribute='value']
		
		driver.findElement(By.xpath("//input[@placeholder='E-Mail Address']")).sendKeys("abc@gmail.com");
		
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("abcq123");
		
		driver.findElement(By.xpath("//input[@value='Login']")).click();
		
		Thread.sleep(5000);
		
		driver.close();

		

	}

}
