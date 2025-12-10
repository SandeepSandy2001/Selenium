package radiocheckboxes;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RadioBox 
{
	WebDriver driver;
	
	@BeforeMethod
	public void setup()
	{
		driver = new ChromeDriver();
		driver.get("https://echoecho.com/htmlforms10.htm");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
				
	}
	@Test
	public void RadioBoxTest1()
	{
		Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Milk']")).isSelected());
		Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Butter']")).isSelected());
		Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Cheese']")).isSelected());
		
	}
	@Test
	public void RadioBoxTest2() throws InterruptedException
	{
//       ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", driver.findElement(By.xpath("//input[@value='Milk']")));	
//		Thread.sleep(3000);	
//		((JavascriptExecutor)driver).executeScript("arguments[0].click();", driver.findElement(By.xpath("//input[@value='Milk']")));
		
		WebElement element=driver.findElement(By.xpath("//input[@value='Milk']"));
		JavascriptExecutor js= (JavascriptExecutor)driver;	
		js.executeScript("arguments[0].scrollIntoView(true);",element);
		Thread.sleep(3000);
		js.executeScript("arguments[0].click();", element);
		Thread.sleep(3000);
		
		Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Milk']")).isSelected());
		Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Butter']")).isSelected());
		Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Cheese']")).isSelected());
		
	}
	@Test
	public void RadioBoxTest3() throws InterruptedException
	{
		
//        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", driver.findElement(By.xpath("//input[@value='Cheese']")));
//		Thread.sleep(3000);
//		((JavascriptExecutor)driver).executeScript("arguments[0].click();", driver.findElement(By.xpath("//input[@value='Cheese']")));
		
		WebElement element=driver.findElement(By.xpath("//input[@value='Cheese']"));
		JavascriptExecutor js= (JavascriptExecutor)driver;	
		js.executeScript("arguments[0].scrollIntoView(true);",element);
		Thread.sleep(3000);
		js.executeScript("arguments[0].click();", element);
		Thread.sleep(3000);
		
		Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Milk']")).isSelected());
		Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Butter']")).isSelected());
		Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Cheese']")).isSelected());
		
	}
	@AfterMethod
	public void teardown()
	{
		driver.quit();
	}

}
