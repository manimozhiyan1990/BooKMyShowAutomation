package utilities;

import org.json.JSONArray;
import org.json.JSONObject;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class JsonUtility {

    public static Object[][] getJsonData(String filePath) {

        Object[][] data = null;

        try {

            String text =
                    new String(Files.readAllBytes(Paths.get(filePath)));

            JSONArray jsonArray = new JSONArray(text);

            int totalRows = jsonArray.length();
            int totalCols = 7;

            data = new Object[totalRows][totalCols];

            for (int i = 0; i < totalRows; i++) {

                JSONObject row = jsonArray.getJSONObject(i);

                data[i][0] = row.getString("testCaseId");
                data[i][1] = row.getString("city");
                data[i][2] = row.getString("movieName");
                data[i][3] = row.getString("theatre");
                data[i][4] = row.getString("showDate");
                data[i][5] = row.getString("showTime");
                data[i][6] = row.getInt("seatCount");
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return data;
    }
}