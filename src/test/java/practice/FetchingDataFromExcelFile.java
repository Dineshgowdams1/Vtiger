package practice;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;

import genericUtility.ExcelUtility;

public class FetchingDataFromExcelFile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
//		FileInputStream fis = new FileInputStream("C:\\Users\\admin\\OneDrive\\Desktop\\TestDataExcel.xlsx");
//		Workbook wb = WorkbookFactory.create(fis);
		ExcelUtility eutil = new ExcelUtility();
		String value  = eutil.getDataFromExcel("Actors",0,2);
		System.out.println(value);
//		String value = c.getStringCellValue();
//		System.out.println(value);
//		Cell c2 = wb.getSheet("Cartoon").getRow(2).getCell(1);
//		String value2 = c2.getStringCellValue();
//		System.out.println(value2);

	}

}
