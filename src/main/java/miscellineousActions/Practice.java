package miscellineousActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Practice 
{
	WebDriver driver;
	@BeforeMethod
	public void setUp()
	{
		driver = new ChromeDriver();
		driver.get("https://www.kvb.co.in/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void MouseHoverTest()
	{
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//a[text()='Business']")))
		.pause(2000)
		.moveToElement(driver.findElement(By.xpath("//a[@href='#b-services'] ")))
		.pause(2000)
		.moveToElement(driver.findElement(By.xpath("//a[text()='Payment Gateway']"))).click()
		.build()
		.perform();
	}
	
	@AfterMethod
	public void tearDown() throws InterruptedException 
	{
		Thread.sleep(3000);
		driver.quit();
		
	}
		

}
