package Utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {

    // Columns: A=#, B=Name, C=Phone, D=Pincode, E=City, F=State, G=Address, H=Expected, I=Scenario
    public static Object[][] readCheckoutData(String filePath, String sheetName) {
        DataFormatter fmt = new DataFormatter();
        List<Object[]> rows = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook wb = new XSSFWorkbook(fis)) {

            Sheet sheet = wb.getSheet(sheetName);
            if (sheet == null) {
                throw new IllegalStateException("Sheet not found: " + sheetName);
            }

            for (int r = 1; r <= sheet.getLastRowNum(); r++) {
                Row row = sheet.getRow(r);
                // Skip blank rows and the summary rows at the bottom (their '#' cell is empty)
                if (row == null || fmt.formatCellValue(row.getCell(0)).trim().isEmpty()) {
                    continue;
                }
                Object[] data = new Object[8];
                for (int c = 1; c <= 8; c++) {
                    data[c - 1] = fmt.formatCellValue(row.getCell(c));
                }
                rows.add(data);
            }
        } catch (IOException e) {
            throw new RuntimeException("Could not read Excel file: " + filePath, e);
        }
        return rows.toArray(new Object[0][]);
    }
}