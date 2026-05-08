package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {

    WebDriver driver;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    By registerLink = By.linkText("Register");

    By firstName = By.id("customer.firstName");
    By lastName = By.id("customer.lastName");
    By address = By.id("customer.address.street");
    By city = By.id("customer.address.city");
    By state = By.id("customer.address.state");
    By zipCode = By.id("customer.address.zipCode");
    By phone = By.id("customer.phoneNumber");
    By ssn = By.id("customer.ssn");

    By username = By.id("customer.username");
    By password = By.id("customer.password");
    By confirmPassword = By.id("repeatedPassword");

    By registerButton = By.xpath("//input[@value='Register']");

    public void clickRegisterLink() {
        driver.findElement(registerLink).click();
    }

    public void enterFirstName(String fname) {
        driver.findElement(firstName).sendKeys(fname);
    }

    public void enterLastName(String lname) {
        driver.findElement(lastName).sendKeys(lname);
    }

    public void enterAddress(String addr) {
        driver.findElement(address).sendKeys(addr);
    }

    public void enterCity(String cityName) {
        driver.findElement(city).sendKeys(cityName);
    }

    public void enterState(String stateName) {
        driver.findElement(state).sendKeys(stateName);
    }

    public void enterZipCode(String zip) {
        driver.findElement(zipCode).sendKeys(zip);
    }

    public void enterPhone(String phoneNum) {
        driver.findElement(phone).sendKeys(phoneNum);
    }

    public void enterSSN(String ssnNum) {
        driver.findElement(ssn).sendKeys(ssnNum);
    }

    public void enterUsername(String user) {
        driver.findElement(username).sendKeys(user);
    }

    public void enterPassword(String pass) {
        driver.findElement(password).sendKeys(pass);
    }

    public void enterConfirmPassword(String confirmPass) {
        driver.findElement(confirmPassword).sendKeys(confirmPass);
    }

    public void clickRegisterButton() {
        driver.findElement(registerButton).click();
    }

    public void registerUser(String fname, String lname,
                             String addr, String cityName,
                             String stateName, String zip,
                             String phoneNum, String ssnNum,
                             String user, String pass,
                             String confirmPass) {

        enterFirstName(fname);
        enterLastName(lname);
        enterAddress(addr);
        enterCity(cityName);
        enterState(stateName);
        enterZipCode(zip);
        enterPhone(phoneNum);
        enterSSN(ssnNum);
        enterUsername(user);
        enterPassword(pass);
        enterConfirmPassword(confirmPass);

        clickRegisterButton();
    }
}