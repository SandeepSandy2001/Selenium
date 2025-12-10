package WebElementsMethod;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;

public class WebElementsMethods3 {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();
		
		System.out.println(driver.findElement(By.id("username")).getLocation().getX());
		
		System.out.println(driver.findElement(By.id("username")).getLocation().getY());
		
		System.out.println(driver.findElement(By.id("username")).getSize().getHeight());
		
		System.out.println(driver.findElement(By.id("username")).getSize().getWidth());
		
		System.out.println(driver.findElement(By.id("username")).getRect().getX());
		
		System.out.println(driver.findElement(By.id("username")).getRect().getY());
		
		System.out.println(driver.findElement(By.name("username")).getRect().getHeight());
		
		System.out.println(driver.findElement(By.name("username")).getRect().getWidth());
		
		driver.quit();
	}

}
