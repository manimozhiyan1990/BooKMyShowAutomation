package dataprovider;

import org.testng.annotations.DataProvider;
import utilities.JsonUtility;

import java.io.IOException;

public class JsonDataProvider {

    @DataProvider(name = "SimpleBookingData")
    public Object[][] getBookingData() throws IOException {
        String path = System.getProperty("user.dir") + "/src/test/resources/bookingData.json";

        return JsonUtility.getJsonData(path);
    }
}