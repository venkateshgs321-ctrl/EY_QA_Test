package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class AccountServicesPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By openAccountLink = By.linkText("Open New Account");
    private By accountTypeDropdown = By.id("type");
    private By openNewAccountBtn = By.cssSelector("input[value='Open New Account']");
    private By newAccountId = By.id("newAccountId");
    private By logOutLink = By.linkText("Log Out");
    private By customerLoginHeader = By.cssSelector("#leftPanel h2");

    public AccountServicesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String createSavingsAccount() {
        driver.findElement(openAccountLink).click();
        new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(accountTypeDropdown)))
                .selectByVisibleText("SAVINGS");
        driver.findElement(openNewAccountBtn).click();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(newAccountId)).getText();
    }

    public String logout() {
        wait.until(ExpectedConditions.elementToBeClickable(logOutLink)).click();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(customerLoginHeader)).getText();
    }
}
