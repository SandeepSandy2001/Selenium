package DropDowntesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DropDownTesting1 {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.com/");
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		//driver.findElement(By.className("a-button-text")).click();
		
		//driver.findElement(By.id("searchDropdownBox")).click();
		//driver.findElement(By.id("searchDropdownBox")).sendKeys("Women's Fashion");
		
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Mens T-shirt");
		
		driver.findElement(By.id("nav-search-submit-button")).click();
		
	}

}
