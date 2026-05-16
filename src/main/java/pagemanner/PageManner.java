package pagemanner;

import org.openqa.selenium.WebDriver;

import pageobjects.ForgotPasswordPageObjects;
import pageobjects.LoginPageObjects;
import pageobjects.RegisterPageObjects;

public class PageManner {
	
	WebDriver driver;
	
	public PageManner(WebDriver driver)
	{
		
		this.driver = driver;
		
	}
	
	public RegisterPageObjects registerpage()
	{
		return new RegisterPageObjects();
	}
	
	public LoginPageObjects loginpage()
	{
		return new LoginPageObjects(driver);
	}
	
	public ForgotPasswordPageObjects forgotpasswordpage()
	{
		return new ForgotPasswordPageObjects();
	}

}
