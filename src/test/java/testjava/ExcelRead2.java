package testjava;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelRead2 {

	public static void main(String[] args) throws IOException {
		FileInputStream fis=new FileInputStream("E:\\Book1.xlsx");
		//below 2 lines is example of nonstatic factory method
		XSSFWorkbook wb=new XSSFWorkbook(fis);
		XSSFSheet ws=wb.getSheet("Sheet1");
  System.out.println("last row number is"+ ws.getLastRowNum());
  //getLastRowNum will give index of last row adn index counting starts from 0. 
  //so if 5 rows are there,we will get 4 as output
  System.out.println("last row number is"+ ws.getPhysicalNumberOfRows());
  //getPhysicalNumberOfRows method counting strts with 1 normally.exact count of rows comes as it is in this method
  //getPhysicalNumberOfRows excludes empty rows 
  
  
  System.out.println("1st row has columns of number"+ ws.getRow(0).getLastCellNum());
  //count strts from 1 for columns/cells in above method

  System.out.println("last row number is"+ ws.getRow(0).getPhysicalNumberOfCells());
  //gives count of cells in the row excluding blank cells
  
  System.out.println(ws.getRow(0).getCell(0)); //first row frist cell value prints here
  
  
	}

}
