package day7;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertsDemo {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.hyrtutorials.com/p/alertsdemo.html");
		
		driver.manage().window().maximize();
		
		Thread.sleep(5000); //it will wait for 5 seconds
		
		driver.findElement(By.id("alertBox")).click();
		Thread.sleep(5000);
		
		Alert al = driver.switchTo().alert();
		Thread.sleep(5000);
		al.accept();
		
		Thread.sleep(5000);
		
		driver.findElement(By.id("confirmBox")).click();
		Thread.sleep(5000);
		Alert al1= driver.switchTo().alert();
		
		al1.dismiss();
		Thread.sleep(5000);
		
		
		driver.findElement(By.id("promptBox")).click();
		Thread.sleep(5000);
		
		Alert al2=driver.switchTo().alert();
		Thread.sleep(5000);

		al2.sendKeys("Shiva");
		Thread.sleep(5000);

		al2.accept();
		
		Thread.sleep(5000);
		
		WebElement text = driver.findElement(By.id("output"));
		
		System.out.println(text.getText());

		Thread.sleep(5000);

		driver.close();

		

	}

}
