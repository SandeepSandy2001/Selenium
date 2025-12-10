package d21;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;

public class FirstTestCase {

	public static void main(String[] args) 
	{
		//Launch Browser (Chrome)
		ChromeDriver driver = new ChromeDriver();
		//WebDriver driver = new ChromeDriver();
		
		//Open URl htpps://demo.opencart.com/
		driver.get("https://www.dell.com/");
		
		//Validate titke should be "Computers, Monitors & Technology Solutions | Dell India
		String act_title = driver.getTitle();
		{
			if(act_title.equals("Computers, Monitors & Technology Solutions | Dell India"))
			{
				System.out.println("Test Passed");
			}
			else
			{
				System.out.println("Test Failed");
			}
		}
		
		//closing the browser
		//driver.close();
		driver.quit();
		
	}

}
