package DropDowntesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownTesting2 {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://amazon.in/");
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		driver.findElement(By.className("a-button-text")).click();
		
		WebElement drop = driver.findElement(By.id("searchDropdownBox"));
	    Select s1 = new Select(drop);
	    s1.selectByIndex(12);
	    Thread.sleep(3000);
	    
	    driver.quit();
	    

	}

}
