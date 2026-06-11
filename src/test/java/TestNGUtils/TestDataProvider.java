package TestNGUtils;

import org.testng.annotations.DataProvider;

public class TestDataProvider {

    @DataProvider(name = "Data")
    public static Object[][] getRabbitData(){

        int startRow = 2;
        int endRow = 4;

        Object[][] data = new Object[endRow - startRow + 1][1];

        int index = 0;
        for (int r = startRow; r <= endRow; r++) {
            data[index][0] = r;
            index++;
        }

        return data;
    }
}