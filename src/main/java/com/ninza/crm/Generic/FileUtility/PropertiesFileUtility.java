package com.ninza.crm.Generic.FileUtility;




import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;


/**
 * PropertiesFileUtility helps in reading data from properties files.
 * It is mainly used for fetching configuration values like URL, browser, username, and password.
 *
 * Functions:
 * - Read property value by key
 * 
 * Author: Siuli Mandal
 * 
 **/


public class PropertiesFileUtility {
	public String readDataFromPropertiesFile(String key) throws IOException {
		//Get the java representation object of physical file
		FileInputStream fis = new FileInputStream("./resources/commondata.properties");
		//Create file type Object
		Properties prop= new Properties();
		//load all keys
		prop.load(fis);
		//read data with the help of keys
		String data = prop.getProperty(key);
		return data;
	}

}