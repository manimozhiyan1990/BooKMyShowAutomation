package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class SearchMoviePage {

    WebDriver driver;

    public SearchMoviePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//span[contains(text(),'Search for Movies')]")
    WebElement searchBox;


    public WebElement getMovieTitle(String movieName) {

        return driver.findElement(
                By.xpath("//h1[normalize-space()='" + movieName + "']"));
    }


    public void enterMovieName(String movieName) {
        searchBox.click();
        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(searchBox));


        searchBox.sendKeys(movieName);
        searchBox.sendKeys(Keys.ENTER);

    }

    public void verifyMovieName(String movieName) {

        String actualMovieName = getMovieTitle(movieName).getText();

        Assert.assertEquals(actualMovieName, movieName);
    }
}
