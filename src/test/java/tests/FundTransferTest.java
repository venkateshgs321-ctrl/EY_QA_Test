package tests;

import Base.BaseTest;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AccountServicesPage;
import pages.RegisterPage;
import pages.TransferFundsPage;

import java.io.ByteArrayInputStream;

public class FundTransferTest extends BaseTest {

    @Test(description = "Verify E2E User Registration, Account Creation, and Fund Transfer")
    @Description("Registers a dynamic user, opens a savings account, and validates an internal fund transfer.")
    public void verifyEndToEndFundTransfer() {
        String dynamicUser = "qa_" + System.currentTimeMillis();
        addScreenshot("Step 1: Opened ParaBank Homepage");

        // 1. Click Register link & create fresh user
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.clickRegisterLink();
        addScreenshot("Step 2: Navigated to Registration Form");

        registerPage.registerUser(dynamicUser, "Pass@123");
        Assert.assertEquals(registerPage.getWelcomeHeader(), "Welcome " + dynamicUser);
        addScreenshot("Step 2: User Registered Successfully - " + dynamicUser);

        // 2. Open Savings Account & capture dynamic ID
        AccountServicesPage accountPage = new AccountServicesPage(driver);
        String savingsAccountId = accountPage.createSavingsAccount();
        Assert.assertFalse(savingsAccountId.isEmpty(), "New account ID should be generated");
        addScreenshot("Step 3: New Savings Account Created - ID " + savingsAccountId);

        // 3. Transfer $150 to the new account
        TransferFundsPage transferPage = new TransferFundsPage(driver);
        String confirmation = transferPage.transferAmount("150", savingsAccountId);
        Assert.assertEquals(confirmation, "Transfer Complete!");
        addScreenshot("Step 4: Fund Transfer of $150 Completed");

        // 4. Log out and verify redirect to Customer Login
        String loginHeader = accountPage.logout();
        Assert.assertEquals(loginHeader, "Customer Login");
        addScreenshot("Step 6: Logged Out Successfully");
    }

}
