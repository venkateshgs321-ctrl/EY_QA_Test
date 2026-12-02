package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class GoogleHomePage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By searchbox= By.name("q");
    private final By toolsqalink = By.xpath("//h3[text()='Selenium Automation tool - Software Engineering']");

    public GoogleHomePage (WebDriver driver){

        this.driver = driver ;
        this.wait = new WebDriverWait(driver,Duration.ofSeconds(10));
    }

    public void open(){
        driver.get("https://google.com");
    }

    public void searchFor(String query){
          WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(searchbox));

          input.clear();
          input.sendKeys(query);
          input.sendKeys(Keys.ENTER);
          wait.until(ExpectedConditions.titleContains(query));
    }

    public String getPageTitle(){
        return driver.getTitle();
    }

    public void clickToolsQALink(){
      WebElement  link=   wait.until(ExpectedConditions.visibilityOfElementLocated(toolsqalink));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({behavior : 'auto', block : 'center'})",link);

        wait.until(ExpectedConditions.elementToBeClickable(toolsqalink)).click();

    }
}
