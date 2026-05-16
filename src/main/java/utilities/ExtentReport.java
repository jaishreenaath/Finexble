package utilities;

import java.io.File;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReport {
	
	public static ExtentSparkReporter spark;
	
	public static ExtentReports extent;
	
	public static void startreport()
	{
		
		 File file = new File(System.getProperty("user.dir") + "/Reports");
		 
	        if (!file.exists()) {
	        	
	        	file.mkdir(); // create folder if missing
	           
	        }
					
			String reportPath = System.getProperty("user.dir") +"/Reports/Automation Report.html";
			
			spark = new ExtentSparkReporter(reportPath);
			
			extent = new ExtentReports();
			
			extent.attachReporter(spark);
			
			extent.setSystemInfo("Project", "Finexeble");
			
			extent.setSystemInfo("Tester", "Jaishreenaatth");
			
			extent.setSystemInfo("Environment", "Demo");
			
		
	}
	
	   public static void endReport() {
		   
	        if (extent != null) {
	        	
	            extent.flush();
	            
	            System.out.println("Extent Report Generated Successfully!");
	            
	        }
	    }
	

}
