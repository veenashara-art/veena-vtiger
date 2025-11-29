package genericUtility;
import java.io.FileInputStream;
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
/**
* This is an utility class which deals with Excel file
*
* @author veena
* @version 29-10-25
*/
public class ExcelUtility {
/**
* This is a generic method to fetch single cell data from Excel file
*
* @param sheetName
* @param rowIndex
* @param cellIndex
* @return
* @throws EncryptedDocumentException
* @throws IOException
*/
public String getSingleCellDataFromExcel(String sheetName, int rowIndex, int cellIndex)

throws EncryptedDocumentException, IOException {
FileInputStream fis = new FileInputStream(IpathUtility.excelPath);
Workbook wb = WorkbookFactory.create(fis);
Cell c = wb.getSheet(sheetName).getRow(rowIndex).getCell(cellIndex);
DataFormatter df = new DataFormatter();
String value = df.formatCellValue(c);
return value;
}
public ArrayList<String> getMultipleCellDataFromExcel(String sheetName, int startRowIndex, int startCellIndex)

throws EncryptedDocumentException, IOException {
FileInputStream fis = new FileInputStream(IpathUtility.excelPath);
Workbook wb = WorkbookFactory.create(fis);
Sheet sh = wb.getSheet("insects");
int lastRowNum = sh.getLastRowNum();
ArrayList<String> a1 = new ArrayList<String>();
DataFormatter df = new DataFormatter();
for (int i = startRowIndex; i <= lastRowNum; i++)
{
Row r = sh.getRow(i);
int lastCellNum = r.getLastCellNum();
for (int j = startCellIndex; j < lastCellNum; j++)
{
Cell c = r.getCell(j);
String value = df.formatCellValue(c);
a1.add(value);
}

}
return a1;
}
/**
* This method is used to write the data to existing excel file
* @param sheetName
* @param rowIndex
* @param cellIndex
* @param cellValue
* @throws EncryptedDocumentException
* @throws IOException
*/
public void writeDataToExcel(String sheetName,int rowIndex,int cellIndex,String cellValue) throws
EncryptedDocumentException, IOException
{
FileInputStream fis=new FileInputStream(IpathUtility.excelPath);
Workbook wb=WorkbookFactory.create(fis);
Cell c=wb.getSheet(sheetName).createRow(rowIndex).createCell(cellIndex);
c.setCellValue(cellValue);
Cell c1=wb.createSheet(sheetName).createRow(rowIndex).createCell(cellIndex);
c1.setCellValue(cellValue);
FileOutputStream fos=new FileOutputStream(IpathUtility.excelPath);
wb.write(fos);

}
/**
* This method is used to create new empty sheet to write the data
* @param sheetName
* @param rowIndex
* @param cellIndex
* @param cellValue
* @throws EncryptedDocumentException
* @throws IOException
*/
public void writeDataToExstingExcel(String sheetName,int rowIndex,int cellIndex,String cellValue) throws
EncryptedDocumentException, IOException
{
FileInputStream fis=new FileInputStream(IpathUtility.excelPath);
Workbook wb=WorkbookFactory.create(fis);
Cell c=wb.getSheet(sheetName).createRow(rowIndex).createCell(cellIndex);
c.setCellValue(cellValue);
FileOutputStream fos=new FileOutputStream(IpathUtility.excelPath);
wb.write(fos);
}
/**
* this will create an empty sheet if the name is already exist
* @param sheetName
* @param rowIndex
* @param cellIndex
* @param cellValue
* @throws EncryptedDocumentException
* @throws IOException
*/
public void writeData(String sheetName,int rowIndex,int cellIndex,String cellValue) throws
EncryptedDocumentException, IOException
{
FileInputStream fis=new FileInputStream(IpathUtility.excelPath);
Workbook wb=WorkbookFactory.create(fis);
Cell c;
try
{
c=wb.getSheet(sheetName).createRow(rowIndex).createCell(cellIndex);
}
catch(Exception e)
{
c=wb.createSheet(sheetName).createRow(rowIndex).createCell(cellIndex);
}
c.setCellValue(cellValue);
FileOutputStream fos=new FileOutputStream(IpathUtility.excelPath);
wb.write(fos);
}
}
