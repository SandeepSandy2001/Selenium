package d21;

import org.openqa.selenium.chrome.ChromeDriver;

public class Demo {

	public static void main(String[] args) 
	{
		 //Launch Browser(Chrome)
		ChromeDriver driver = new ChromeDriver();
		
		//2) Open Url https://demo.nopcommerce.com
		driver.get("https://demo.nopcommerce.com/");
		
		// 3) Validate title should be "nonCommerce demo store"
		
	    String act_title = driver.getTitle();
	    {
	    	if(act_title.equals("nonCommerce demo store. Home page title"))
	    	{
	    		System.out.println("Test Passed");
	    	}
	    	else
	    	{
	    		System.out.println("Test Failed");
	    	}
	    }
		//4) close page
	    driver.quit();
		
	}

}
