package excelread;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReadMain {
	
	static FileInputStream F; 
	static XSSFWorkbook w;
	static XSSFSheet s;
	
	public static String getStringData(int a, int b) throws IOException
	{
		F=new FileInputStream("C:\\Users\\Arya\\Desktop\\Book1.xlsx");
		w=new XSSFWorkbook(F);
		s=w.getSheet("Sheet1");
		XSSFRow r=s.getRow(a);
		XSSFCell c=r.getCell(b);
		return c.getStringCellValue();
	}
	
	public static int getIntegerData(int a, int b) throws IOException
	{
		F=new FileInputStream("C:\\Users\\Arya\\Desktop\\Book1.xlsx");
		w=new XSSFWorkbook(F);
		s=w.getSheet("Sheet1");
		XSSFRow r=s.getRow(a);
		XSSFCell c=r.getCell(b);
		int y=(int) c.getNumericCellValue(); //type casting
		return y;
	}
	
	public static void main(String[] args) throws IOException {
		
		System.out.println(ExcelReadMain.getStringData(1, 0));
		System.out.println(ExcelReadMain.getIntegerData(1, 1));
		
		System.out.println(ExcelReadMain.getStringData(2, 0));
		System.out.println(ExcelReadMain.getIntegerData(2, 1));
		
		System.out.println(ExcelReadMain.getStringData(3, 0));
		System.out.println(ExcelReadMain.getIntegerData(3, 1));
		
		System.out.println(ExcelReadMain.getStringData(4, 0));
		System.out.println(ExcelReadMain.getIntegerData(4, 1));

	}

}
