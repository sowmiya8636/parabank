// TransactionPage.java

package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TransactionPage {

    WebDriver driver;

    // Constructor
    public TransactionPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    By findTransactionLink = By.linkText("Find Transactions");

    By amountField = By.id("amount");

    By findButton = By.xpath("//button[text()='Find Transactions']");

    By transactionResult = By.xpath("//table[@id='transactionTable']");

    By noResultMessage = By.xpath("//p[contains(text(),'No transactions found')]");

    // Methods
    public void openTransactionPage() {
        driver.findElement(findTransactionLink).click();
    }

    public void enterAmount(String amount) {
        driver.findElement(amountField).sendKeys(amount);
    }

    public void clickFindButton() {
        driver.findElement(findButton).click();
    }

    public boolean isTransactionDisplayed() {
        return driver.findElement(transactionResult).isDisplayed();
    }

    public boolean isNoResultMessageDisplayed() {
        return driver.findElement(noResultMessage).isDisplayed();
    }
}