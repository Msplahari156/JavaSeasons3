package testjava;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelWriteDemo1 {

	public static void main(String[] args) throws IOException {
		
		FileInputStream fis=new FileInputStream("E:\\javaworkspace\\JavaSeasons3\\Book1.xlsx");
		
		XSSFWorkbook wb=new XSSFWorkbook(fis);
	     XSSFSheet ws=	wb.getSheet("Sheet1"); //nonstatic factory method ex
	     //case 1 modifying existing cell
	     //second row second cell row 1 cell 1
	     ws.getRow(1).getCell(1).setCellValue("priya");//the cell value is changed
	     
	     //case 2 creating a cell in existing sheet
	     
	     ws.getRow(1).createCell(3).setCellValue("add cell");
	     
	     //case 3 creating a row and cell in it 
	     
	     ws.createRow(7).createCell(0).setCellValue("passsed");
	    
	     
	     FileOutputStream fos=    new FileOutputStream("E:\\javaworkspace\\JavaSeasons3\\Book1.xlsx");
	     
	     //the file stream is 
	     wb.write(fos);
    wb.close();
	}

}
