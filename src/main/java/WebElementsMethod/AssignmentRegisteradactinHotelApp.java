package WebElementsMethod;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentRegisteradactinHotelApp {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();
		driver.findElement(By.linkText("New User Register Here")).click();
		
		//driver.findElement(By.id("Submit")).submit();
		driver.findElement(By.id("username")).sendKeys("Docky123");
		driver.findElement(By.id("password")).sendKeys("Sandy@123");
		driver.findElement(By.id("re_password")).sendKeys("Sandy@123");
		driver.findElement(By.id("full_name")).sendKeys("Bavu Sandeep");
		driver.findElement(By.id("email_add")).sendKeys("bavusandeep123@gmail.com");
		Thread.sleep(10000);
		driver.findElement(By.id("tnc_box")).click();
		driver.findElement(By.id("Submit")).click();
		
		
	}

}
