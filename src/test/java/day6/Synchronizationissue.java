package day6;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Synchronizationissue {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.manage().window().maximize();
		
		Thread.sleep(5000); //it will wait for 5 seconds
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); 
		//it took 2 seconds to enter the value
		
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
		
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		//nosuchelement exception - Synchronization issue
		
		//when application speed does not match automation script speed, we get synchronization issue
		
		//How do you handle it
		//by using wait commands -
		//1) implicit wait command
		//2) explicit wait command
		//3) fluent wait command
		
		//Thread.sleep() - whatever time we provide, it will wait for it
		//In this case, we provided 5 seconds, though application was slow by 2 seconds, it wasted 3 seconds
		//This will cause slow performance of script
		
		//Thread.sleep() is a java command
		

	}

}
