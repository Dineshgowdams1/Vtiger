package practice;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import genericUtility.ExcelUtility;

public class FetchingMultipleDataFromExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {

//		FileInputStream fis = new FileInputStream("C:\\Users\\admin\\OneDrive\\Desktop\\TestDataExcel.xlsx");
//		Workbook wb = WorkbookFactory.create(fis);
//		Sheet sh = wb.getSheet("Birds");
//		DataFormatter df = new DataFormatter();
//		for(int i=1; i<=sh.getLastRowNum(); i++) {
//			Row r = sh.getRow(i);
//			for(int j=0; j<r.getLastCellNum(); j++) {
//				Cell c = r.getCell(j);
//				String value = df.formatCellValue(c);
//				System.out.println(value+" ");
//			}
//			System.out.println();
//		}
		ExcelUtility eutil = new ExcelUtility();
		ArrayList<String> all = eutil.getMultipleDataFromExcel("Birds", 1, 2);
		System.out.println(all);
	}

}
