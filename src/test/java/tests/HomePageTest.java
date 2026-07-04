package tests;

import base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;

public class HomePageTest extends BaseClass {
    HomePage homePage;
    @Test
    public void verifyHomePage() {

        System.out.println("Home Page Test Running");
        homePage = new HomePage(driver);
        String expectedUrl = "https://in.bookmyshow.com/explore/home/chennai";
        String actualTitle = driver.getTitle();
        String actualUrl = driver.getCurrentUrl();
        System.out.println("Page Title: " + actualTitle);
        System.out.println("Current URL: " + actualUrl);

        Assert.assertEquals(homePage.getCurrentUrl(), expectedUrl, "Current URL is incorrect");

        Assert.assertFalse(homePage.getPageTitle().isEmpty(), "Page title is empty");

    }
        @Test(priority = 2)
        public void verifyGuiElements() {
            Assert.assertTrue(homePage.isLogoDisplayed(),
                    "BookMyShow logo is not displayed");

            Assert.assertTrue(homePage.isSearchBoxEnabled(),
                    "Search box is not enabled");
            Assert.assertTrue(homePage.isSignInButtonDisplayed(),
                    "Sign In button is not displayed");

            Assert.assertTrue(homePage.isRecommendedSectionDisplayed(),
                    "Recommended Movies section is not displayed");


        }
    }