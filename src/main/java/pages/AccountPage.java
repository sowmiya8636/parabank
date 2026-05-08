package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountPage {

    WebDriver driver;

    // Constructor
    public AccountPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    By accountsOverview = By.linkText("Accounts Overview");

    By accountNumber = By.xpath("//table[@id='accountTable']/tbody/tr[1]/td[1]");

    By accountBalance = By.xpath("//table[@id='accountTable']/tbody/tr[1]/td[2]");

    By accountDetails = By.xpath("//table[@id='accountTable']/tbody/tr[1]/td[1]/a");

    // Methods
    public void openAccountsOverview() {
        driver.findElement(accountsOverview).click();
    }

    public boolean isAccountNumberDisplayed() {
        return driver.findElement(accountNumber).isDisplayed();
    }

    public boolean isBalanceDisplayed() {
        return driver.findElement(accountBalance).isDisplayed();
    }

    public void openAccountDetails() {
        driver.findElement(accountDetails).click();
    }

    public String getAccountNumber() {
        return driver.findElement(accountNumber).getText();
    }

    public String getAccountBalance() {
        return driver.findElement(accountBalance).getText();
    }
}