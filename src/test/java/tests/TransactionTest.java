package tests;

import base.baseTest;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.TransactionPage;

public class TransactionTest extends baseTest {

    @Test
    public void verifyTransactionSearch() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login("john", "demo");

        TransactionPage transactionPage =
                new TransactionPage(driver);

        transactionPage.openTransactionPage();

        transactionPage.enterAmount("100");

        transactionPage.clickFindButton();

        Assert.assertTrue(
                transactionPage.isTransactionDisplayed()
        );
    }

    @Test
    public void verifyEmptyTransactionSearch() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login("john", "demo");

        TransactionPage transactionPage =
                new TransactionPage(driver);

        transactionPage.openTransactionPage();

        transactionPage.clickFindButton();

        Assert.assertTrue(
                transactionPage.isNoResultMessageDisplayed()
        );
    }
}