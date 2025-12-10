package DropDowntesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown {

	public static void main(String[] args) 
	{
		
		
			WebDriver driver = new ChromeDriver();
			try
			{
			driver.get("https://www.amazon.in/");
			driver.manage().window().maximize();
		
			//WebElement drop = driver.findElement(By.id("searchDropdownBox"));
			//Select s1 = new Select(drop);
			//s1.selectByIndex(12);
			//s1.selectByValue("search-alias=computers");
			//s1.selectByVisibleText("Electronics");
			
			//new Select(driver.findElement(By.id("searchDropdownBox"))).selectByIndex(12);
			//new Select(driver.findElement(By.id("searchDropdownBox"))).selectByValue("search-alias=luggage");
			new Select(driver.findElement(By.id("searchDropdownBox"))).selectByVisibleText("Sports, Fitness & Outdoors");
			driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();
			Thread.sleep(3000);		
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		driver.quit();
		
	}

}
