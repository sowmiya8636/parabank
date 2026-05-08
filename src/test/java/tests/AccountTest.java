package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.baseTest;
import pages.AccountPage;
import pages.LoginPage;

public class AccountTest extends baseTest {

    @Test
    public void verifyAccountOverview() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login("john", "demo");

        AccountPage accountPage =
                new AccountPage(driver);

        accountPage.openAccountsOverview();

        Assert.assertTrue(
                accountPage.isAccountNumberDisplayed()
        );

        Assert.assertTrue(
                accountPage.isBalanceDisplayed()
        );
    }

    @Test
    public void verifyAccountDetails() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login("john", "demo");

        AccountPage accountPage =
                new AccountPage(driver);

        accountPage.openAccountsOverview();

        accountPage.openAccountDetails();

        Assert.assertTrue(
                driver.getPageSource()
                        .contains("Account Details")
        );
    }
}