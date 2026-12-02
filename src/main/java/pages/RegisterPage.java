package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegisterPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By registerLink = By.linkText("Register");

    private By firstName = By.id("customer.firstName");
    private By lastName = By.id("customer.lastName");
    private By street = By.id("customer.address.street");
    private By city = By.id("customer.address.city");
    private By state = By.id("customer.address.state");
    private By zipCode = By.id("customer.address.zipCode");
    private By phone = By.id("customer.phoneNumber");
    private By ssn = By.id("customer.ssn");
    private By username = By.id("customer.username");
    private By password = By.id("customer.password");
    private By confirmPassword = By.id("repeatedPassword");
    private By registerBtn = By.cssSelector("input[value='Register']");
    private By welcomeTitle = By.cssSelector("#rightPanel h1.title");

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickRegisterLink() {
        wait.until(ExpectedConditions.elementToBeClickable(registerLink)).click();
    }

    public void registerUser(String user, String pass) {
        driver.findElement(firstName).sendKeys("Alex");
        driver.findElement(lastName).sendKeys("Tester");
        driver.findElement(street).sendKeys("123 Automation St");
        driver.findElement(city).sendKeys("Chennai");
        driver.findElement(state).sendKeys("TN");
        driver.findElement(zipCode).sendKeys("600001");
        driver.findElement(phone).sendKeys("9876543210");
        driver.findElement(ssn).sendKeys("123-45-6789");
        driver.findElement(username).sendKeys(user);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(confirmPassword).sendKeys(pass);
        driver.findElement(registerBtn).click();
    }

    public String getWelcomeHeader() {
        return driver.findElement(welcomeTitle).getText();
    }
}
