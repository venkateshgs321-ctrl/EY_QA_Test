package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class TransferFundsPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By transferFundsLink = By.linkText("Transfer Funds");
    private By amountInput = By.id("amount");
    private By toAccountDropdown = By.id("toAccountId");
    private By transferBtn = By.cssSelector("input[value='Transfer']");
    private By successHeading = By.cssSelector("#showResult h1.title");

    public TransferFundsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String transferAmount(String amount, String targetAccountId) {
        driver.findElement(transferFundsLink).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(amountInput)).sendKeys(amount);

        By targetOption = By.cssSelector("#toAccountId option[value='" + targetAccountId + "']");
        wait.until(ExpectedConditions.presenceOfElementLocated(targetOption));
        new Select(driver.findElement(toAccountDropdown)).selectByVisibleText(targetAccountId);
        driver.findElement(transferBtn).click();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successHeading)).getText();
    }
}
