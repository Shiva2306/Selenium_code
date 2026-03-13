package day5;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

public class Fluentwaitexample {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();

        
        // Fluent Wait declaration
        Wait<WebDriver> myWait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(10))     // max wait time
                .pollingEvery(Duration.ofSeconds(2))     // check every 2 sec
                .ignoring(NoSuchElementException.class);

        // Wait until username field is visible
        WebElement txtUsername = myWait.until(driver1 ->
                driver1.findElement(By.xpath("//input[@name='username']"))
        );

        txtUsername.sendKeys("Admin");

        driver.quit();
    }
}
