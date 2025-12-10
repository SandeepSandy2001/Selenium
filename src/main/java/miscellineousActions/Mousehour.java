package miscellineousActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class Mousehour
{   
	WebDriver driver;
	@BeforeMethod
	public void setup() 
	{
		driver = new ChromeDriver();
		driver.get("https://www.kvb.co.in/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void mousehourTest() throws InterruptedException
	{
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//a[text()='Personal']")))
    	.pause(2000)
     	.moveToElement(driver.findElement(By.xpath("//a[text()='Cards ']")))
		.pause(2000)
		.click(driver.findElement(By.xpath("//a[text()='Prestige']")))
		.build() //integrate
		.perform(); //execute
		Thread.sleep(3000);
		
	}
	@AfterMethod
	public void teardown() throws InterruptedException
	{
		Thread.sleep(3000);
		this.driver.quit();
	}	

}
