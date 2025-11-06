package com.ninza.crm.Generic.FileUtility;




import java.io.FileReader;
import java.io.IOException;
import java.text.ParseException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;


/**
 * JsonFileUtility helps in reading and writing data from JSON files.
 * It is mainly used for loading configuration or test data.
 *
 * Functions:
 * - Read JSON key value
 * - Update JSON data
 * 
 * Author: Siuli Mandal
 **/



public class JsonFileUtility {

	public String readDataFromJsonFile(String key) throws IOException, ParseException, org.json.simple.parser.ParseException {
		
		//Get the java representation object of physical file
		FileReader fr = new FileReader("./resources/commondata.json");
		//parse json physical file into java object using JSONparser class
		JSONParser parser = new JSONParser();
		Object obj = parser.parse(fr);
		//convert java object to JSON object (Down Casting)
		JSONObject jsonObj = (JSONObject) obj;
		//read data using get()
		String data = (String) jsonObj.get(key);

//        long l = (long)jsonObj.get(key);
//        int data = (int)l;
		return data;
	}
}
