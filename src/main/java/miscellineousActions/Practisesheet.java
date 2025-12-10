package miscellineousActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Practisesheet 
{   WebDriver driver;
	@BeforeMethod
	public void setup() 
	{
		driver = new ChromeDriver();
		driver.get("https://www.kvb.co.in/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void practisehover() throws InterruptedException
	{
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//a[text()='Agriculture']")))
    	.pause(2000)
 		.moveToElement(driver.findElement(By.xpath("//a[text()='Financial Inclusion ']")))
		.pause(2000)
		.click(driver.findElement(By.xpath("//a[text()='Pradhan Mantri Jan-Dhan Yojana (PMJDY)']")))
		.build() //integrate
		.perform(); //execute
		Thread.sleep(3000);
	}
	@AfterMethod
	public void teardown() throws InterruptedException
	{
		Thread.sleep(3000);
		driver.quit();
	}	

}