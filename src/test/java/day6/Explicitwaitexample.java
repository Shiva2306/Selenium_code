package day6;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Explicitwaitexample {

	public static void main(String[] args) throws InterruptedException {
	
		WebDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.manage().window().maximize();
		
		Thread.sleep(5000); //it will wait for 5 seconds
		
		//Explicit wait - 1) declaration & 2) usage
		
		//Here finding the element is inclusive
		
		
		//Declaration 
		WebDriverWait mywait =new WebDriverWait(driver, Duration.ofSeconds(10));
		
		//usage
		mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='username']"))).sendKeys("Admin");
		
		mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='password']"))).sendKeys("admin123");
		
		mywait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']"))).click();


		
		

	}

}
