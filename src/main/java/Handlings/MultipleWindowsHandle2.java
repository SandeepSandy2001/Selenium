package Handlings;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class MultipleWindowsHandle2 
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
	public void MultipleWindowHandleTest2() throws InterruptedException
	{
		//capture home window ID
		String homeWindowID = driver.getWindowHandle();
		
		driver.findElement(By.xpath("//img[contains(@src,'google-play')]")).click();
		
		//capture all windows/tabs ids handles
		Set<String> AllWindowsIDS = driver.getWindowHandles();
		
		//switch to the google play store tab
		Iterator<String> it = AllWindowsIDS.iterator();
		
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
		Thread.sleep(3000);
		
		//Switch to home window
		driver.switchTo().window(homeWindowID);
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//img[contains(@src,'ios-butt')]")).click();
		
		//Switch to TestFlight - appletab
		AllWindowsIDS = driver.getWindowHandles();
		
		//switch to IOS store tab
		 it= AllWindowsIDS.iterator();
		
		while(it.hasNext())
		{
			driver.switchTo().window(it.next());
			if(driver.getTitle().equals("TestFlight - Apple"))
			{
				break;
			}
		}
		System.out.println("Test Flight");
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//a[text()='Terms of Service']")).click();
		Thread.sleep(3000);
		driver.switchTo().window(homeWindowID);
	}
	@AfterMethod
	public void teardwon() throws InterruptedException
	{
		Thread.sleep(3000);
		driver.quit();
	}

}
