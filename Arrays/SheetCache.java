import java.util.Arrays;

public class SheetCache {

    public static boolean areSheetsEqual(
            Object[][] a,
            Object[][] b) {

        return Arrays.deepEquals(a, b);
    }

    public static int sheetDigest(
            Object[][] grid) {

        return Arrays.deepHashCode(grid);
    }

    public static void main(String[] args) {

        Object[][] sheet1 = {
                {"Name", "Mark"},
                {100, 95.5},
                {new Object[]{"A", "B"}}
        };

        Object[][] sheet2 = {
                {"Name", "Mark"},
                {100, 95.5},
                {new Object[]{"A", "B"}}
        };

        System.out.println(
                areSheetsEqual(sheet1, sheet2));

        System.out.println(
                sheetDigest(sheet1));

        System.out.println(
                sheetDigest(sheet2));
    }
}
