package utitlities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	private static Properties prop;
	private static FileInputStream fis;
     public static String  get(String key) throws IOException {
    	 String path = System.getProperty("user.dir")+"\\src\\test\\resources\\config.properties";
    	  fis = new FileInputStream(path);
    	 prop = new Properties();
    	 prop.load(fis); 
    	 return prop.getProperty(key);
     }
}
