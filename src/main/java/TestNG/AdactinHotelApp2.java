package TestNG;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AdactinHotelApp2 
{
	
	@BeforeMethod
	public void setup()
	{
		System.out.println("Browser Started...");
		System.out.println("App Launched..");
	}
	
	@Test(priority=1)
	public void loginTest()
	{
		System.out.println("Login Successfull..");
		System.out.println("Browser closed..");
	}
	
	@Test(priority=2)
	public void registrationTest()
	{
		System.out.println("Registration Successfull..");
		
	}
	
	@Test(priority=3)
	public void forgotPasswordTest()
	{
		System.out.println("Forgot password successfull..");	
	}
	
	@Test(priority=4)
	public void ChangePasswordTest()
	{
		System.out.println("ChangePassword Successfull..");	
	}
	
	@AfterMethod
	public void teardown()
	{
		System.out.println("Browser closed");
	}

}
