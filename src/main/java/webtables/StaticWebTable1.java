package webtables;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class StaticWebTable1 
{
	WebDriver driver;
	
	@BeforeMethod
	public void setUp()
	{
		driver = new ChromeDriver();
		driver.get("https://www.timeanddate.com/worldclock/");
		driver.manage().window().maximize();
	}
	@Test
	public void WebTableTest()
	{
	    String Part1 = "//table/tbody/tr[";
	    String Part2 = "]/td[1]";
	
	      for(int i=1;i<=36;i++)
	       {
		       System.out.println(driver.findElement(By.xpath(Part1+i+Part2)).getText());
	       }
	}
	@AfterMethod
		public void teardown()
		{
			driver.quit();
		}
	}
	

