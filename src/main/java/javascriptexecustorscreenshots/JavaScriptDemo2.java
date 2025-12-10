package javascriptexecustorscreenshots;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class JavaScriptDemo2 
{
	WebDriver driver;
	
	@BeforeMethod
	public void setUp()
	{
		driver = new ChromeDriver();
		driver.get("https://www.pepperfry.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void JavaScriptDemoTest1() throws InterruptedException
	{
        	
		//Down casting 
		
		JavascriptExecutor js= (JavascriptExecutor)driver;		
		js.executeScript("window.scrollBy(0,11000)");
		
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//div[text()='Sell on Pepperfry']")).click();
	}
	@AfterMethod
	public void teardown() throws InterruptedException
	{
		Thread.sleep(2000);
		driver.quit();
	}

}
