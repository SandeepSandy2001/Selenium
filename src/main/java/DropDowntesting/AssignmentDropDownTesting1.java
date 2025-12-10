package DropDowntesting;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;

public class AssignmentDropDownTesting1 {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.linkText("Create new account")).click();
		
		new Select(driver.findElement(By.id("day"))).selectByValue("21");
		Thread.sleep(3000);
		
		new Select(driver.findElement(By.name("birthday_month"))).selectByValue("2");
		Thread.sleep(3000);
		
		new Select(driver.findElement(By.id("year"))).selectByValue("2001");
		
		driver.quit();
		
	}

}
