package tests;

import base.baseTest;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.TransferPage;

public class FundTransferTest extends baseTest {

    @Test
    public void verifyFundTransfer() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login("john", "demo");

        TransferPage transferPage =
                new TransferPage(driver);

        transferPage.openTransferPage();

        transferPage.enterAmount("500");

        transferPage.clickTransferButton();

        Assert.assertTrue(
                transferPage.isTransferSuccessful()
        );
    }
}