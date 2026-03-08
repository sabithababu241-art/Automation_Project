package utilities_Package;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class UtilLogin {
		 public static String getCellValue(String xlPath,String sheetName,int rowNum,int colNum)
		 {
			 try{
				 FileInputStream file=new FileInputStream((xlPath));
			 
					 XSSFWorkbook wb=new XSSFWorkbook(file); 
				 
				 XSSFSheet sheet=wb.getSheet(sheetName);
				 XSSFRow row=sheet.getRow(rowNum);
				 XSSFCell cell=row.getCell(colNum);
				 
				 DataFormatter formatter=new DataFormatter();
				 return formatter.formatCellValue(cell);
				 
			 } catch (IOException e) {
				 e.printStackTrace();
				 return "";
			 }
		 }
		 
		 public static int getRowCount(String xlPath,String sheetName) {
			 try{
				 FileInputStream file=new FileInputStream((xlPath));
			 
					 XSSFWorkbook wb=new XSSFWorkbook(file);
				 
				 XSSFSheet sheet=wb.getSheet(sheetName);
				 
				 return sheet.getPhysicalNumberOfRows();
				 
			 }catch (IOException e) {
				 e.printStackTrace();
				 return 0;
			 }
		 }
}
