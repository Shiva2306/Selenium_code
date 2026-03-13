package day5;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Synchronization {

	public static void main(String[] args) throws InterruptedException {
		

		  WebDriver driver = new ChromeDriver();
		     driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		     
		     driver.manage().window().maximize();
		     
		   Thread.sleep(5000);
		   //We wasted 3 seconds- this will alter performance of the application
		   //Thread.sleep is a java command
		     
		     //waits commands - implicit, explicit & fluent wait - they are used to handle synchronization issue
		     
		    // driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		     //2 second it took to enter the value
		   
		   //This application is taking 2 seconds to load the elements
		     
		     
		     driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");  
		     driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
		     
		     
		    // driver.findElement(By.xpath("button[@type='submit']")).click();
		     
		     driver.findElement(By.cssSelector(".oxd-form-actions")).click();
	}

}
