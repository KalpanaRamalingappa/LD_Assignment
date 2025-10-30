package utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcelData {
	FileInputStream fis;
	HashMap<String, HashMap<String, String>> map = new HashMap<String, HashMap<String, String>>();

	public HashMap<String, HashMap<String, String>> readExcelData() {

		try {
			fis = new FileInputStream(
					"C:\\Users\\haris\\Downloads\\ANZ_BorrowerEstimation-main\\src\\test\\Resources\\testdata.xlsx");
			XSSFWorkbook workbook = new XSSFWorkbook(fis);
			XSSFSheet sheet = workbook.getSheet("Credentials");
			Iterator<Row> rowIterator = sheet.iterator();
			while (rowIterator.hasNext()) {
				HashMap<String, String> creds = new HashMap<String, String>();
				Row row = rowIterator.next();
				if (row.getCell(0) != null || (row.getCell(1) != null) || (row.getCell(2) != null)) {
					creds.put(row.getCell(1).getStringCellValue(), row.getCell(2).getStringCellValue());
					map.put(row.getCell(0).getStringCellValue(), creds);
				}
			}
			System.out.println(map);

		} catch (IOException e) {

			e.printStackTrace();
		}
		return map;
	}
}
