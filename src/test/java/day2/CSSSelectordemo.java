package day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSSelectordemo {

	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriver driver = new ChromeDriver(); //Launch the browser
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login"); //Launch the application
		
		driver.manage().window().maximize(); //Maximize the browser window
		
		Thread.sleep(5000);
		
		//CSS Selector combinations
		
		//tagname with id  - Tagname#idvalue - done
		//tagname with classname - Tagname.classvalue 
		//tagname with attribute & value - Tagname[attribute='value']  
		
		//note that entering tagname is optional
		
		//inspect & do ctrl F - to check matching element
		
		driver.findElement(By.cssSelector("#input-email")).sendKeys("abc@gmail.com");
		
      // driver.findElement(By.cssSelector("input#input-password")).sendKeys("abc");
		
		driver.findElement(By.cssSelector("[type='password']")).sendKeys("abc");
		
		driver.findElement(By.cssSelector("input.btn")).click();
		
		Thread.sleep(5000);

		driver.close();

	}

}
