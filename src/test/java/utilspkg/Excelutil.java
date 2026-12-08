
package utilspkg;

import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Excelutil {

    public static Object[][] getData(String filePath, String sheetName) throws Exception {
        FileInputStream fis = new FileInputStream(filePath);
        Workbook wb = WorkbookFactory.create(fis);
        Sheet sheet = wb.getSheet(sheetName);

        int rows = sheet.getLastRowNum();
        Object[][] data = new Object[rows][1];
        DataFormatter formatter = new DataFormatter();

        for (int i = 1; i <= rows; i++) {
            data[i - 1][0] = formatter.formatCellValue(sheet.getRow(i).getCell(0));
        }

        wb.close();
        fis.close();
        return data;
    }
}