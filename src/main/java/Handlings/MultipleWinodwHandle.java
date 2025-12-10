package Handlings;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class MultipleWinodwHandle 
{
	WebDriver driver;
	
	@BeforeMethod
	public void setup()
	{
		driver = new ChromeDriver();
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();
		
	}
	@Test
	public void MultipleWindowHandleTest() throws InterruptedException
	{
		String homeWindowID = driver.getWindowHandle();
	    driver.findElement(By.xpath("//img[contains(@src,'google-play')]")).click();
	    
	 // capture the window/tabs Ids/handles
	    Set<String> allWindowsIDS = driver.getWindowHandles();
	    
	  //switch to google play store tab 
	    Iterator<String> it = allWindowsIDS.iterator();
	    while(it.hasNext())
	    {
	    	driver.switchTo().window(it.next());
	    	if(driver.getTitle().equals("Not Found"))
	    	{
	    		break;
	    	}
	    }
	    driver.findElement(By.xpath("//input[@name='q']")).sendKeys("Selenium");
	    driver.findElement(By.xpath("//input[@value='Search']")).click();
	    Thread.sleep(2000);
	}
	@AfterMethod
	public void teardown() throws InterruptedException
	{
		Thread.sleep(2000);
		driver.quit();

	}

}
