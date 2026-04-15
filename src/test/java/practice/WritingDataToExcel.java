package practice;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import genericUtility.ExcelUtility;

public class WritingDataToExcel {

	public static void main(String[] args) throws EncryptedDocumentException, FileNotFoundException, IOException {
		
//		FileInputStream fis = new FileInputStream("C:\\Users\\admin\\OneDrive\\Desktop\\TestDataExcel.xlsx");
//		Workbook wb = WorkbookFactory.create(fis);
//		Sheet sh = wb.getSheet("Birds");
//		Row r = sh.getRow(2);
//		Cell c = r.createCell(2);
//		c.setCellValue("peacok");
//		FileOutputStream fos = new FileOutputStream("C:\\Users\\admin\\OneDrive\\Desktop\\TestDataExcel.xlsx");
//		wb.write(fos);
						
		ExcelUtility eutil = new ExcelUtility();
		eutil.writeDataToExcel("Birds", 2, 4, "peacok");

	}

}
