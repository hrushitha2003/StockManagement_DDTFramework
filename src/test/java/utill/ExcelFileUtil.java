package utill;


import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

import org.apache.poi.ss.formula.functions.Index;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelFileUtil {
	
	Workbook wb;
	
	
	//construction for reading excel path
	public ExcelFileUtil(String ExcelPath) throws Throwable {
		
		FileInputStream fi=new FileInputStream(ExcelPath);
		wb = WorkbookFactory.create(fi);		
	}
	
	//count no of rows in a sheet
	public int RowCount(String sheetname) {
		return wb.getSheet(sheetname).getLastRowNum();
	}
	
	//method for getting cell type data
	public String getcellData(String sheetname,int row,int column) {
		String data="";
		if(wb.getSheet(sheetname).getRow(row).getCell(column).getCellType()==CellType.NUMERIC) {
			int celldata = (int) wb.getSheet(sheetname).getRow(row).getCell(column).getNumericCellValue();
			
			//convert int to string
			data = String.valueOf(celldata);
		}
		else {
			data = wb.getSheet(sheetname).getRow(row).getCell(column).getStringCellValue();
		}
		return data;	
	}
	
	//method for writing result
	public void setCellData(String sheetname,int row,int column,String status,String WriteExel) throws Throwable {
		
		//get sheet from wb
		Sheet ws= wb.getSheet(sheetname);
		
		//get row from sheet
		Row rowNum = ws.getRow(row);
		
		//create cell into row
		Cell cell= rowNum.createCell(column);
		
		//write status into cell
		cell.setCellValue(status);
		if(status.equalsIgnoreCase("pass")) {
			CellStyle style=wb.createCellStyle();
			Font font=wb.createFont();
			font.setBold(true);
			style.setFillForegroundColor(IndexedColors.GREEN.getIndex());
			style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			style.setFont(font);
			rowNum.getCell(column).setCellStyle(style);
		}
		else if(status.equalsIgnoreCase("fail")) {
			CellStyle style=wb.createCellStyle();
			Font font=wb.createFont();
			font.setBold(true);
			style.setFillForegroundColor(IndexedColors.RED.getIndex());
			style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			style.setFont(font);
			rowNum.getCell(column).setCellStyle(style);
		}
		else if(status.equalsIgnoreCase("blocked")){
			CellStyle style=wb.createCellStyle();
			Font font=wb.createFont();
			font.setBold(true);
			style.setFillForegroundColor(IndexedColors.BLUE.getIndex());
			style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			style.setFont(font);
			rowNum.getCell(column).setCellStyle(style);
		}
		
		FileOutputStream fo=new FileOutputStream(WriteExel);
		wb.write(fo);
		
		
	}
	

}
