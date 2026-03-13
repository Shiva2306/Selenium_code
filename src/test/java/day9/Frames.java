package day9;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://v1.training-support.net/selenium/iframes/");
		
		driver.manage().window().maximize();
		
		Thread.sleep(5000);
		
		
		//switch inside a frame using 3 ways - id, index number, webelement
		
		//WebElement frame1 = driver.findElement(By.xpath("//iframe[@src='/selenium/frame1']"));
		
		//driver.switchTo().frame(frame1);
		
		driver.switchTo().frame(0);
		
		driver.findElement(By.id("actionButton")).click();
		
		driver.switchTo().defaultContent();
		
		Thread.sleep(5000);

		
		//WebElement frame2 = driver.findElement(By.xpath("//iframe[@src='/selenium/frame2']"));

		
        //  driver.switchTo().frame(frame2);
		
		driver.switchTo().frame(1);

		
		
		driver.findElement(By.id("actionButton")).click();
		
	}

}
