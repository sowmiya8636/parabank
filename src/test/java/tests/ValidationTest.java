package tests;

import base.baseTest;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.RegisterPage;

public class ValidationTest extends baseTest {

    @Test
    public void verifyEmptyFieldValidation() {

        RegisterPage registerPage =
                new RegisterPage(driver);

        registerPage.clickRegisterLink();

        registerPage.clickRegisterButton();

        Assert.assertTrue(
                driver.getPageSource()
                        .contains("required")
        );
    }

    @Test
    public void verifyPasswordMismatch() {

        RegisterPage registerPage =
                new RegisterPage(driver);

        registerPage.clickRegisterLink();

        registerPage.enterPassword("demo123");

        registerPage.enterConfirmPassword("wrong123");

        registerPage.clickRegisterButton();

        Assert.assertTrue(
                driver.getPageSource()
                        .contains("Passwords")
        );
    }
}