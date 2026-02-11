

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.*;
public class ReadExcelExample {
    public static void main(String[] args) {
        String excelFilePath = "E:\\CAPSTONE Assignment Intermidate\\EmployeeData.xlsx";

        try {
            // 1. Open the Excel file
            FileInputStream fis = new FileInputStream(new File(excelFilePath));

            // 2. Create a Workbook instance
            Workbook workbook = WorkbookFactory.create(fis);

            // 3. Get the first sheet
            Sheet sheet = workbook.getSheetAt(0);

            // 4. Get the header row
            Row headerRow = sheet.getRow(0);
            int totalColumns = headerRow.getLastCellNum();

            // 5. Iterate through rows
            for (Row row : sheet) {
                // Skip empty rows
                if (row == null) continue;

                // Iterate through each column dynamically
                for (int cn = 0; cn < totalColumns; cn++) {
                    Cell cell = row.getCell(cn, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);

                    switch (cell.getCellType()) {
                        case STRING:
                            System.out.print(cell.getStringCellValue() + " | ");
                            break;
                        case _NONE:
                            break;
                        case NUMERIC:
                            if (DateUtil.isCellDateFormatted(cell)) {
                                System.out.print(cell.getDateCellValue() + " | ");
                            } else {
                                System.out.print(cell.getNumericCellValue() + " | ");
                            }
                            break;
                        case BOOLEAN:
                            System.out.print(cell.getBooleanCellValue() + " | ");
                            break;
                        case FORMULA:
                            System.out.print(cell.getCellFormula() + " | ");
                            break;
                        case BLANK:
                            System.out.print("BLANK | ");
                            break;
                        case ERROR:
                            break;
                        default:
                            System.out.print("UNKNOWN | ");
                    }
                }
                System.out.println(); // Move to next row
            }

            // 6. Close workbook and file stream
            workbook.close();
            fis.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
