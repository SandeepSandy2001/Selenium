package webtables;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class StaticWebTable2 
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
	    String Part2 = "]/td[";
	    String Part3="]";
	    
	      for(int i=1;i<=36;i++)
	       {
	    	  for(int j=1;j<=8;j++)
	    	  {
		       System.out.print(driver.findElement(By.xpath(Part1+i+Part2+j+Part3)).getText()+"\t");
	    	  }
	    	  System.out.println();
	       }
	}
	@AfterMethod
	public void teardown()
	{
		driver.quit();
	}
}


