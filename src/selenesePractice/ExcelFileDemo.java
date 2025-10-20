package selenesePractice;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import javax.xml.crypto.dsig.spec.XSLTTransformParameterSpec;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelFileDemo {
	
	public void readExcelData() throws IOException
	{
		File fl=new File("E:\\userData.xlsx");
		
		FileInputStream fis=new FileInputStream(fl);
		
		Workbook wb=new XSSFWorkbook(fis);
		
		Sheet sh=wb.getSheet("Sheet1");
		
		int rows=sh.getLastRowNum();
		
		for(int i=0;i<rows;i++) {
			
			Row rw=sh.getRow(i);
			
			for(int j=0;j<rw.getLastCellNum();j++) {
				System.out.println(rw.getCell(j).getStringCellValue()+ " ");
			}
			
			System.out.println();
		}
		
	}

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
			ExcelFileDemo ed=new ExcelFileDemo();
			ed.readExcelData();
	}

}
