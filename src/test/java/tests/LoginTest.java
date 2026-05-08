package tests;

import base.baseTest;

import com.parabank.utilities.ConfigReader;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.LoginPage;

public class LoginTest extends baseTest {

    @Test
    public void verifyValidLogin() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                ConfigReader.getUsername(),
                ConfigReader.getPassword()
        );

        Assert.assertTrue(
                driver.getTitle().contains("ParaBank")
        );
    }

    @Test
    public void verifyInvalidLogin() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.enterUsername("wronguser");

        loginPage.enterPassword("wrongpass");

        loginPage.clickLogin();

        String error =
                loginPage.getErrorMessage();

        Assert.assertFalse(
                error.isEmpty()
        );
    }
}