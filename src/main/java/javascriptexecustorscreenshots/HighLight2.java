package javascriptexecustorscreenshots;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HighLight2 
{
	WebDriver driver;
	
	@BeforeMethod
	public void setUp()
	{
		driver = new ChromeDriver();
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void HighLighTest() throws InterruptedException 
	{
		WebElement UserNameTextBox = driver.findElement(By.xpath("//input[@name='username']"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].style.border='3px solid red'",UserNameTextBox);
		UserNameTextBox.sendKeys("reyaz0806");
		
		WebElement PasswordTextBox = driver.findElement(By.xpath("//input[@name='password']"));
		//JavascriptExecutor js1 = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].style.border='3px solid blue'", PasswordTextBox);
		
		PasswordTextBox.sendKeys("reyaz123");
		
		Thread.sleep(3000);	
		driver.findElement(By.xpath("//input[@name='login']")).click();
		
		Thread.sleep(2000);
		
		Assert.assertEquals(driver.getTitle(), "Adactin.com - Search Hotel");
		
	}
	
	@AfterMethod
	public void teardown() throws InterruptedException
	{
		Thread.sleep(2000);
		driver.quit();
	}

}
