package seleniumClass;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.IOException;

public class excelData {
    public static void main(String[] args) throws IOException {

        String fileLoc = "C:\\Users\\Admin\\IdeaProjects\\first_class\\Test-data\\flipkart.xlsx";

        XSSFWorkbook wbook = new XSSFWorkbook(fileLoc);

        XSSFSheet sheet1 = wbook.getSheet("Saranya1");

        int RowsCount = sheet1.getPhysicalNumberOfRows();

        int cellCount = sheet1.getRow(0).getLastCellNum();


        for(int i=1;i < RowsCount;i++){
            XSSFRow row = sheet1.getRow(i);
            for(int j = 0;j < cellCount ; j++){
                XSSFCell cell = row.getCell(j);
                String stringCellValue = cell.getStringCellValue();
                System.out.println(stringCellValue);
            }
        }






    }
}
