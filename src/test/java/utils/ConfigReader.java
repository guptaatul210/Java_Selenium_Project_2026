package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	
//	private static Properties prop;
//
//    public ConfigReader(String env) {
//        prop = new Properties();
//        try {
//        	String path = "src/test/resources/config/config.properties";
//            //String path = "src/test/resources/config/" + env + ".properties";
//            FileInputStream fis = new FileInputStream(path);
//            prop.load(fis);
//        } catch (IOException e) {
//            e.printStackTrace();
//            throw new RuntimeException("Failed to load properties for env: " + env);
//        }
//    }
//
//    public static String get(String key) {
//        return prop.getProperty(key);
//    }
	
	
	
    private static Properties properties;

    static {
        try {
            FileInputStream fis = new FileInputStream("src/test/resources/config/config.properties");
            properties = new Properties();
            properties.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public ConfigReader(String env) {
		// TODO Auto-generated constructor stub
	}

	public static String get(String key) {
        return properties.getProperty(key);
    }
}
