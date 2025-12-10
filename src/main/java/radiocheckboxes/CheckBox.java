package radiocheckboxes;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CheckBox 
{
	WebDriver driver;
	
	@BeforeMethod
	public void setUp()
	{
		driver = new ChromeDriver();
		driver.get("https://echoecho.com/htmlforms09.htm");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	
	@Test
	public void CheckBoxTest1()
	{
        Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Milk']")).isSelected());
		Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Butter']")).isSelected());
		Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Cheese']")).isSelected());
		
	}
	@Test
	public void CheckBoxTest2() throws InterruptedException
	{
		List<WebElement> allchecks= driver.findElements(By.xpath("//td[@class='table5']/child::input[@type='checkbox']"));
		
		for(WebElement check:allchecks) 
		{
			if(check.isSelected()) 
			{
			//check.click();
               ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", check);			
				Thread.sleep(3000);
				((JavascriptExecutor)driver).executeScript("arguments[0].click();", check);
			}
			
		}
        Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Milk']")).isSelected()); //all unckecked
		Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Butter']")).isSelected());
		Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Cheese']")).isSelected());
		
	}
	@Test
	public void CheckBoxTest3() throws InterruptedException
	{
		List<WebElement> allchecks= driver.findElements(By.xpath("//td[@class='table5']/child::input[@type='checkbox']"));
		
		for(WebElement check:allchecks) 
		{
			if(!check.isSelected()) 
			{
			//check.click();
				((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", check);			
				Thread.sleep(3000);
				((JavascriptExecutor)driver).executeScript("arguments[0].click();", check);
			}
			
		}
        Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Milk']")).isSelected()); //All checked 
		Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Butter']")).isSelected());
		Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Cheese']")).isSelected());
		
	}
	@AfterMethod
	public void teardown()
	{
		driver.quit();
	}
	

}
