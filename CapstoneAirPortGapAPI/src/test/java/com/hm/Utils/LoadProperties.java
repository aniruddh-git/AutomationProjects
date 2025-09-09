package com.hm.Utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
	
public class LoadProperties {
	
	public static Properties loadProperties()
	
	{
		
		Properties properties=new Properties();
		
		try {
			FileInputStream fileInputStream=new FileInputStream(FileConstraints.FILE_PATH_CONFIG_PROPERTY);
			
			properties.load(fileInputStream);
			
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		
		return properties;
	}
	
}