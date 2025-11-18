package org.example;

import java.lang.reflect.Method;

public class DriverScript {
    public static void main(String[] args) throws Exception {
        String excelPath = "/Users/shubhamraj/IdeaProjects/SKILL3/src/main/java/org/example/TestSteps.xlsx";
        ExcelUtils.setExcelFile(excelPath, "Sheet1");

        int rowCount = ExcelUtils.getRowCount();
        System.out.println("Total Rows: " + rowCount);

        for (int i = 1; i < rowCount; i++) {
            String keyword = ExcelUtils.getCellData(i, 1);
            String objectName = ExcelUtils.getCellData(i, 2);
            String value = ExcelUtils.getCellData(i, 3);

            System.out.println("Executing Step " + i + ": " + keyword);

            try {
                Method method = ActionKeywords.class.getMethod(keyword, String.class, String.class);
                method.invoke(null, objectName, value);
            } catch (NoSuchMethodException e) {
                System.out.println("⚠️ No method found for keyword: " + keyword);
            }
        }

        System.out.println("Test Execution Completed!");
    }
}