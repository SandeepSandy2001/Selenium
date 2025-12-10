package Handlings;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class WindowHandle 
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
	public void HandleTest() throws InterruptedException
	{
		
	    String HomeWindowID = driver.getWindowHandle();
	    System.out.println(HomeWindowID);
	    
	    driver.findElement(By.xpath("//img[contains(@src,'google-play')]")).click();
	    
	    Set<String> AllWindowIDS = driver.getWindowHandles();
	    System.out.println(AllWindowIDS);
	    
	    Iterator<String> it = AllWindowIDS.iterator();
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
		driver.switchTo().window(HomeWindowID);
              
		
		driver.findElement(By.xpath("//img[contains(@src,'ios-button')]")).click();
		
		AllWindowIDS = driver.getWindowHandles();
		it = AllWindowIDS.iterator();
		while(it.hasNext())
		{
			driver.switchTo().window(it.next());
			if(driver.getTitle().equals("TestFlight - Apple"))
			{
				break;
			}
		}
		driver.findElement(By.xpath("//a[text()='Terms Of Service']")).click();
		
		AllWindowIDS = driver.getWindowHandles();
		it = AllWindowIDS.iterator();
		while(it.hasNext())
		{
			driver.switchTo().window(it.next());
			if(driver.getTitle().equals("Legal - Apple Media Services - Apple"))
			{
				break;
			}
		}
		
		driver.findElement(By.xpath("//a[text()='Choose your country/region']")).click();
		driver.switchTo().window(HomeWindowID);
	}
		@AfterMethod
		public void teardown()
		{
			driver.quit();
			
		}
		
	}


