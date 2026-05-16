package utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ChromeDriverManager implements DriverManager{
	
	WebDriver driver;

	public WebDriver createdriver() {
		
		if (driver==null) {
			
			WebDriverManager.chromedriver().setup();
			
			ChromeOptions opt = new ChromeOptions();
			
			opt.addArguments("--start-maximized");
			
			driver = new ChromeDriver(opt);
			
		}
		
		return driver;
		
	}

	public void closedriver() {
		
		if (driver!=null) 
		{
		
			driver.close();
			
			driver = null;
			
		}
		
	}

}
