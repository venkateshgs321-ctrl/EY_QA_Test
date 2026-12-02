package tests;

import Base.BaseTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.GoogleHomePage;

public class GoogleSearchTest extends BaseTest {

    @Test
    public void verifyGoogleSearchTitle(){
        GoogleHomePage googlePage = new GoogleHomePage(driver);
         String query = "Selenium test";

        googlePage.open();
        addScreenshot("Step 1: Opened Google Homepage");
        googlePage.searchFor(query);
        addScreenshot("Step 2: Searched for 'Selenium test'");
        String actualTitle = googlePage.getPageTitle();

        Assert.assertTrue(
                actualTitle !=null && actualTitle.contains(query),
                "Expected title to contain" + query + "but found : " + actualTitle
        );
        addScreenshot("Step 2: Verified the page title successfully");
        googlePage.clickToolsQALink();
     //  Assert.assertTrue(driver.getCurrentUrl().contains("Selenium"), "Failed to navigate : " + driver.getCurrentUrl());


    }
}
