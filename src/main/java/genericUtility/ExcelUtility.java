package genericUtility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.xmlbeans.impl.xb.xsdschema.ListDocument.List;

/**
 * This is an utility class which deals with excel file
 * @author Dinesh
 * @version 2026-03-23
 */
public class ExcelUtility {
/**
 * This is a genric method to fetch single cell data from Excel file
 * @param SheetName
 * @param rowIndex
 * @param cellindex
 * @return
 * @throws EncryptedDocumentException
 * @throws IOException
 */
	public String getDataFromExcel(String SheetName, int rowIndex, int cellindex) throws EncryptedDocumentException, IOException {

		FileInputStream fis = new FileInputStream(IPathutility.excelPath);
		Workbook wb = WorkbookFactory.create(fis);
		Cell c = wb.getSheet(SheetName).getRow(rowIndex).getCell(cellindex);
		DataFormatter df = new DataFormatter();
		String value = df.formatCellValue(c);
		return value;

	}
	
	/**
	 * 
	 * @param sheetName
	 * @param startRowIndex
	 * @param startCellIndex
	 * @return
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	public ArrayList<String> getMultipleDataFromExcel(String sheetName, int startRowIndex, int startCellIndex) throws EncryptedDocumentException, IOException 
	{
		FileInputStream fis = new FileInputStream(IPathutility.excelPath);
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet(sheetName);
		DataFormatter df = new DataFormatter();
		ArrayList<String> a1 = new ArrayList<String>();
		for(int i=startRowIndex; i<=sh.getLastRowNum();i++) {
			Row r = sh.getRow(i);
			for(int j=startCellIndex; j<r.getLastCellNum();j++) {
				Cell c = r.getCell(j);
				String value = df.formatCellValue(c);
				a1.add(value);
			}
		}
		return a1;
	}
	
	/**
	 * This is a generic method to write a data to excel file.
	 * @param SheetName
	 * @param rowIndex
	 * @param cellIndex
	 * @param value
	 * @throws FileNotFoundException
	 */
	public void writeDataToExcel(String SheetName, int rowIndex, int cellIndex, String value) throws FileNotFoundException, EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream(IPathutility.excelPath);
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet(SheetName);
		Row r = sh.getRow(rowIndex);
		Cell c = r.createCell(cellIndex); 
		c.setCellValue(value);
		FileOutputStream fos = new FileOutputStream(IPathutility.excelPath);
		wb.write(fos);
	}
}
