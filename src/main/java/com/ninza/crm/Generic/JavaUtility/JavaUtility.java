package com.ninza.crm.Generic.JavaUtility;


import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;


/**
 * JavaUtility provides commonly used Java helper methods such as random number generation and
 * date formatting or get current date/time.
 * 
 * Author: Siuli Mandal
 * 
 **/



public class JavaUtility {

	public int generateRandomNumber() {
		return new Random().nextInt(3000);
	}

	public String generateRequiredDateDDMMYY(int days) {
		Date d = new Date();
		SimpleDateFormat simple = new SimpleDateFormat("dd-MM-yyyy");
		simple.format(d);
		Calendar cal = simple.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH, days);
		String reqDate = simple.format(cal.getTime());
		return reqDate;
	}

	public String getSystemDateAndTimeForSS() {
		Date d = new Date();
		String currDateAndTime = d.toString().replace(" ", "_").replace(":", "_");
		return currDateAndTime;
		
	}
}
