package design.hard;
import java.util.*;

public class SpreadSheet {
}



class Spreadsheet {
    private Map<String, String> cells = new HashMap<>();
    private Map<String, List<String>> dependents = new HashMap<>();

    public void setCell(String cell, String value) {
        cells.put(cell, value);
        // For simplicity, assume value is either number or "=A1+B2" etc.
    }

    public int getCell(String cell) {
        String val = cells.get(cell);
        if (val == null) return 0;
        if (!val.startsWith("=")) return Integer.parseInt(val);
        return evaluate(val.substring(1)); // remove '='
    }

    private int evaluate(String formula) {
        String[] parts = formula.split("\\+");
        int sum = 0;
        for (String part : parts) {
            sum += getCell(part);
        }
        return sum;
    }
}

// ✅ Main for Spreadsheet
 class SpreadsheetDemo {
    public static void main(String[] args) {
        Spreadsheet sheet = new Spreadsheet();
        sheet.setCell("A1", "10");
        sheet.setCell("A2", "20");
        sheet.setCell("B1", "=A1+A2");

        System.out.println("A1: " + sheet.getCell("A1")); // 10
        System.out.println("A2: " + sheet.getCell("A2")); // 20
        System.out.println("B1 (A1+A2): " + sheet.getCell("B1")); // 30

        sheet.setCell("A1", "15");
        System.out.println("B1 after updating A1: " + sheet.getCell("B1")); // 35
    }
}
