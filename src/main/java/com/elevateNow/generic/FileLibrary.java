package com.elevateNow.generic;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FileLibrary 
{
	public String propertydata(String key) throws IOException
	{	
		FileInputStream file = new FileInputStream("./TestData/commondata.properties");
		Properties p = new Properties();
		p.load(file);
		String value = p.getProperty(key);
		return value;	
	}
	
	public String ExcelData(String Sheet_name, int row, int cell) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis = new FileInputStream("./TestData/InvalidTestData.xlsx");
		Workbook w = WorkbookFactory.create(fis);
		String InvalidData= w.getSheet(Sheet_name).getRow(row).getCell(cell).getStringCellValue();
		return InvalidData;
	}
}
	
