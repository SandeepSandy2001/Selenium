package Handlings;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FrameHandling 
{
	WebDriver driver;
	@BeforeMethod
	public void SetUp()
	{
		driver = new ChromeDriver();
		driver.get("https://jqueryui.com/droppable/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void FrameHandlingTest()
	{
		Actions action = new Actions(driver);
		
		//to switch to frame 
		//frame(int):here int is the index of frame starts from zero (from top of html)
		
		//driver.switchTo().frame(0);
		
		//driver.switchTo().frame("demo-frame"); it is appliicable for only ID or Name
		
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='demo-frame']")));
		
		action.dragAndDrop(driver.findElement(By.xpath("//div[@id='draggable']")),
		driver.findElement(By.xpath("//div[@id='droppable']")))
		.build().perform();
	}
	
	@AfterMethod
	public void teardown() throws InterruptedException
	{
		Thread.sleep(3000);
		driver.quit();
	}

}
