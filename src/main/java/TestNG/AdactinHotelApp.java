package TestNG;

import org.testng.annotations.Test;

public class AdactinHotelApp 
{
	@Test(priority=1,enabled=true)
	public void loginTest()
	{
		System.out.println("Browser Started...");
		System.out.println("App Launched..");
		System.out.println("Login Successfull..");
		System.out.println("Browser closed..");
	}
	
	@Test(priority=2)
	public void registrationTest()
	{
		System.out.println("Browser Started...");
		System.out.println("App Launched..");
		System.out.println("Registration Successfull..");
		System.out.println("Browser closed..");
	}
	
	@Test(priority=3)
	public void forgotPasswordTest()
	{
		System.out.println("Browser Started..");
		System.out.println("App Launched...");
		System.out.println("Forgot password successfull..");
		System.out.println("Browser closed");
	}
	@Test(priority=4,dependsOnMethods ="loginTest")
	public void ChangePasswordTest()
	{
		System.out.println("Browser Started..");
		System.out.println("App Launched...");
		System.out.println("ChangePassword Successfull..");
		System.out.println("Browser closed");
	}
	
	

}
