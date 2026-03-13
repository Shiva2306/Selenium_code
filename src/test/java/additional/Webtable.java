package additional;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Webtable {

	public static void main(String[] args) {
	
		
		WebDriver driver =new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//1) find total number of rows in a table
		int rows=driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size(); //multiple table
		//int rows=driver.findElements(By.tagName("tr")).size();  // single table
		
		System.out.println("Number of rows:"+rows);  //7
		
		//2) find total number of columns in a table
		
		int cols=driver.findElements(By.xpath("//table[@name='BookTable']//th")).size(); //multiple tables
		//int cols=driver.findElements(By.tagName("th")).size();  //single table
					
		System.out.println("Number of columsn is:"+cols); //4
		
		//3) Read data from specific row and column (ex: 5th row and 1st colum)
		//String bookName=driver.findElement(By.xpath("//table[@name='BookTable']//tr[5]//td[1]")).getText();
		//System.out.println(bookName);  //Master In Selenium
		
		//4) read data from all the rows and colums
		
		/*System.out.println("BookName"+"\t"+"Author"+"\t"+"Subject"+"\t"+"Price");
		
		for(int r=2;r<=rows;r++)
		{
			for(int c=1;c<=cols;c++)
			{
			String value=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td["+c+"]")).getText();
			System.out.print(value+"\t");
			}
			System.out.println();
		}
		
		*/
		
		
		//5) Print book names whose author is Mukesh
		
		/*for(int r=2;r<=rows;r++)
		{
			String authorName=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[2]")).getText();
			
			if(authorName.equals("Mukesh"))
			{
				String bookName=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[1]")).getText();
				System.out.println(bookName+"\t"+authorName);
			}
			
		}
		*/
		
		//6) Find total price of all the books
		
		int total=0;
		for(int r=2;r<=rows;r++)
		{
			String price=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[4]")).getText();
			total=total+Integer.parseInt(price);
			
		}
		
		System.out.println("Total Price of the books:"+total); //7100

	}

}

/*
 1. Purpose of the Program
This Selenium program opens a webpage that contains a book table and performs different operations like counting rows, counting columns, reading table data, and calculating the total price of books.

2. Open Browser and Website
Launch Chrome browser
Set 10 seconds wait
Open the website
Maximize the browser window

3. Find Total Number of Rows
The program finds all rows (tr) in the table and counts them.
Example output:
Number of rows: 7

4. Find Total Number of Columns
The program finds all column headers (th) and counts them.
Example output:
Number of columns: 4

5. Read Data From Specific Cell
You can read data from a particular row and column.
Example:
5th row, 1st column → Book name.

6. Read Data From Entire Table
Using nested loops:
Outer loop → goes through rows
Inner loop → goes through columns
This prints all table data.

7. Print Books Written by "Mukesh"
The program checks the Author column in every row.
If the author name is Mukesh, it prints the book name.

8. Find Total Price of All Books
The program reads the Price column, converts it to a number, and adds all prices.
Example output:
Total Price of the books: 7100

9. Overall Flow
Open browser
Open webpage with table
Count rows and columns
Read table data
Filter books by author
Calculate total price of books
 */
