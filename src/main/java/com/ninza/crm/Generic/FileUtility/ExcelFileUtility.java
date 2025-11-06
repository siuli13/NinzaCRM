package com.ninza.crm.Generic.FileUtility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;



/**
 * ExcelFileUtility helps in reading and writing data from Excel files using Apache POI. It is mainly used for fetching test data.
 *
 * Functions of ExcelFileUtility:
 * - Read cell data
 * - Write cell data
 * - Get row and cell count
 * 
 * Author: Siuli Mandal
 **/


public class ExcelFileUtility {
	public String toReadDataFromExcelFile(String string, int rowNum, int cellNum)
			throws EncryptedDocumentException, IOException {
		//Get the java representation object of physical file
		FileInputStream fis = new FileInputStream("./resources/TestData.xlsx");
		//Create file type Object
		Workbook wb = WorkbookFactory.create(fis);
		//get control of sheet, row, cell and read data from cell
		String data = wb.getSheet(string).getRow(rowNum).getCell(cellNum).toString();
		//close the workbook
		wb.close();
		return data;
		
		
	}

}