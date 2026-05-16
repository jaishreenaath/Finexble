package base;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.ui.Select;

import utilities.DriverManager;

public class Base {
	
	public static WebDriver driver;	
	
	public void startdriver(DriverManager d)
	{
		driver = d.createdriver();
	}
	
	public void stopdriver(DriverManager d)
	{
		
		d.closedriver();
		
	}	
	
	public static void url(String text)
	{
		driver.get(text);
	}
	
	public static void hold(int a)
	{
		try {
			Thread.sleep(a);
		} 
		catch (InterruptedException e) {

			e.printStackTrace();
		
		}
	}
	
	public static void newtab()
	{
		
		driver.switchTo().newWindow(WindowType.TAB);
		
	}
	
	public static void dropdown(WebElement ele, String text)
	{
		
		Select s = new Select(ele);
		
		List<WebElement> all = s.getOptions();
		
		for (int i = 0; i < all.size(); i++) {
			
			WebElement e = all.get(i);
			
			String name = e.getText();
			
			if (name.equalsIgnoreCase(text)) {
				
				e.click();
				
				break;	
				
			}
			
		}
		
	}
	
	
	public static void windowshand(int n)
	{
		
		Set<String> all = driver.getWindowHandles();
		
		List<String> li = new ArrayList<String>(all);
		
		driver.switchTo().window(li.get(n));
		
	}
	
	public static void sendkey(WebElement ele, String te)
	{
		ele.sendKeys(te);
	}
	
	public static void cli(WebElement ele)
	{
		ele.click();
	}

}
