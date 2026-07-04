package tests;

import base.BaseClass;
import dataprovider.JsonDataProvider;
import org.testng.annotations.Test;
import pages.SearchMoviePage;

public class SearchMovieTest extends BaseClass {
    @Test(
            dataProvider = "SimpleBookingData",
            dataProviderClass = JsonDataProvider.class
    )
    public void testMovieBooking(String testCaseId, String city,String movieName,String theatre,
            String showDate,
            String showTime,
            int seatCount) {

        System.out.println(testCaseId);
        System.out.println(city);
        System.out.println(movieName);
        System.out.println(theatre);
        System.out.println(showDate);
        System.out.println(showTime);
        System.out.println(seatCount);

        SearchMoviePage searchMovie = new SearchMoviePage(driver);

        searchMovie.enterMovieName(movieName);
    }
}