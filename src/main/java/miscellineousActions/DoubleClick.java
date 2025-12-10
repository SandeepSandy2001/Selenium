package miscellineousActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DoubleClick 
{
	WebDriver driver;
	@BeforeMethod
	public void SetUp()
	{
	    driver = new ChromeDriver();
		driver.get("https://selenium-prd.firebaseapp.com/");
		driver.manage().window().maximize();
		
	}
	@Test
	public void DoubleClickTest() throws InterruptedException
	{
		driver.findElement(By.xpath("//input[@id='email_field']")).sendKeys("admin123@gmail.com");
		driver.findElement(By.xpath("//input[@id='password_field']")).sendKeys("admin123");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='Login to Account']")).click();
		Thread.sleep(2000);
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//div[@class='dropdown'][2]"))).click(driver.findElement(By.xpath("//a[text()='Double Click']")));
		action.moveToElement(driver.findElement(By.xpath("//div[@class='dropdown'][2]"))).click(driver.findElement(By.xpath("//a[text()='Double Click']")));
		
		String s = null;
		while(true)
		{
			action.doubleClick(driver.findElement(By.xpath("//button[text()='Double Click']"))).build().perform();
			s=driver.findElement(By.xpath("//p[@id='Selenium")).getText();
			System.out.println(s);
			if(s.contains("5"));
		}
	}
	
	@AfterMethod
	public void teardown() throws InterruptedException
	{
		Thread.sleep(3000);
		driver.quit();
	}

}
