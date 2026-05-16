package utilities;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Screenshot {
	
	WebDriver driver;
	
	public Screenshot(WebDriver driver)
	{
		this.driver = driver;
	}
	
	
	
	public String screencapture()
	{
		TakesScreenshot tk = (TakesScreenshot)driver;
		
		return tk.getScreenshotAs(OutputType.BASE64);
	}

}
