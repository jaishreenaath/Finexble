package utilities;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
	
	public static Properties prop;
	
	public ConfigReader() throws Exception
	{
		prop = new Properties();
			
		InputStream input = getClass().getClassLoader().getSystemResourceAsStream("config.properties");
		
		if (input==null) 
		{
			
			throw new RuntimeException("config.properties not found in resources folder");
			
		}
		
		try {
			
			prop.load(input);
			
		} catch (IOException e) {
			
			e.printStackTrace();
		}

		
	}
	
	
	public String get(String key)
	{
		
		return prop.getProperty(key);
		
	}

}
