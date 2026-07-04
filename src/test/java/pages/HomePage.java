package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);

    }

    @FindBy(xpath = "//img[contains(@alt,'BookMyShow')]")
    WebElement bookMyshowLogo;

    @FindBy(xpath = "//span[contains(text(),'Search for Movies')]")
    WebElement searchBox;

    @FindBy(xpath = "//div[text()='Sign in' or text()='Sign In']")
    WebElement signInButton;

    @FindBy(xpath = "//*[contains(text(), 'Recommended Movies')]")
    private WebElement recommendedMoviesHeading;

    public String getPageTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public boolean isLogoDisplayed() {
        return bookMyshowLogo.isDisplayed();
    }

    public boolean isSearchBoxEnabled() {
        return searchBox.isEnabled();
    }

    public boolean isSignInButtonDisplayed() {
        return signInButton.isDisplayed();
    }

    public boolean isRecommendedSectionDisplayed() {
        return recommendedMoviesHeading.isDisplayed();

    }

}