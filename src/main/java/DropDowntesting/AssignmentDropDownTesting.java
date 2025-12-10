package DropDowntesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentDropDownTesting {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.ebay.com/");
		driver.manage().window().maximize();
		
		//driver.findElement(By.id("gh-cat")).click();
		//driver.findElement(By.id("gh-cat")).sendKeys("Music");	
		
		driver.findElement(By.id("gh-ac")).sendKeys("Mens Jeans");
		driver.findElement(By.className("gh-search-button__label")).click();
		
		Thread.sleep(3000);
		driver.quit();
	}

}
