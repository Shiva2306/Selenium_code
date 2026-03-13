package additional;


import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Datepickerdemo {

	//selecting future date
	static void selectFutureDate(WebDriver driver,String year,String month,String date)
	{
		while(true)
		{
			String currentMonth=driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();//actutal month
			String currentYear=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();//actual year
					
			if(currentMonth.equals(month) && currentYear.equals(year))
				{
						break;
				}
					
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();// Next
					//driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();//Previous
		}
		
		List<WebElement> allDates=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr/td//a"));
		
		for(WebElement dt:allDates)
			{
				if(dt.getText().equals(date))
				{
					dt.click();
					break;
				}
			}
				
	}
	
	
	//selecting past date
		static void selectPastDate(WebDriver driver,String year,String month,String date)
		{
			while(true)
			{
				String currentMonth=driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();//actutal month
				String currentYear=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();//actual year
						
				if(currentMonth.equals(month) && currentYear.equals(year))
					{
							break;
					}
						
				driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();//Previous
			}
			
			List<WebElement> allDates=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr/td//a"));
			
			for(WebElement dt:allDates)
				{
					if(dt.getText().equals(date))
					{
						dt.click();
						break;
					}
				}
					
		}
	
	
	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://jqueryui.com/datepicker/");
		driver.manage().window().maximize();
		
		//switch to frame
		driver.switchTo().frame(0);
		
		//Method1 : using sendkeys()
		//driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("04/05/2024"); //mm/yy//yyyy
		
		
		//Method2 : using date picker 
		driver.findElement(By.xpath("//input[@id='datepicker']")).click(); //opens date picker
		
		String year="2022";
		String month="May";
		String date="10";
		
		//selectFutureDate(driver,year,month,date);
		selectPastDate(driver,year,month,date);
		
	}

}

/*
 1. Purpose of the Program
This Selenium program opens a browser, opens a date picker calendar, moves to a required month and year, and then clicks a specific date.
Example: Select 10 May 2022 from the calendar.

2. Import Statements
The import statements bring Selenium classes needed to:
Open and control the browser
Find elements on the webpage
Work with multiple elements (like all dates in a calendar)
Handle wait time.

3. Class
Datepickerdemo is the main class that contains the program.

4. selectFutureDate() Method
This method selects a future date.

Steps:
Check the current month and year displayed in the calendar.
If it is not the required month/year, click the Next button.
Repeat until the required month and year appear.
Collect all the date numbers from the calendar.
Loop through them and click the required date.

5. selectPastDate() Method
This method selects a past date.
Steps are the same as above, but instead of clicking Next, it clicks the Previous button to move backward in the calendar.

6. main() Method (Program Execution)
Steps performed:
Open Chrome browser
Set implicit wait of 10 seconds
Open the website containing the datepicker
Maximize the browser
Switch to the frame where the calendar exists
Click the date input field to open the calendar
Define the required year, month, and date
Call selectPastDate() to select 10 May 2022

7. Overall Flow
Open website
Open calendar
Move to required month and year
Click the required date
 */

















