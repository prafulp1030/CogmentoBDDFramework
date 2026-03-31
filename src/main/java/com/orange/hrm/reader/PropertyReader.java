package com.orange.hrm.reader;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import com.orange.hrm.exceptions.PropertyFileNotFoundExceptions;

public class PropertyReader {

	public static String getProperty(String key) 
	{

		String path = System.getProperty("user.dir") + "\\src\\test\\resources\\qa-config.properties";
		
		Properties prop = new Properties();

		try (FileInputStream fis = new FileInputStream(path))
		{	
			prop.load(fis);
		} 
		catch (Exception e) 
		{
			throw new PropertyFileNotFoundExceptions("Property file is not found");
		}

		return prop.getProperty(key);
	}

}
