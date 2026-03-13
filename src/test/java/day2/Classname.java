package day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Classname {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver(); //Launch the browser
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login"); //Launch the application
		
		driver.manage().window().maximize(); //Maximize the browser window
		
		Thread.sleep(5000);
		
	//	driver.findElement(By.className("form-control")).sendKeys("abc@gmail.com");
		
		//driver.findElement(By.className("form-control")).sendKeys("a23");
		
		driver.findElement(By.className("btn-primary")).click();

	}

}
