package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utilities.LocatorReader;

public class ForgotPasswordPage {

    WebDriver driver;

    public ForgotPasswordPage(WebDriver driver) {

        this.driver = driver;
    }

    public void enterEmail(String email) {

        driver.findElement(
        By.xpath(
        LocatorReader.getLocator(
        "forgot_email")))
        .sendKeys(email);
    }

    public void clickSendCode() {

        driver.findElement(
        By.xpath(
        LocatorReader.getLocator(
        "forgot_send_code")))
        .click();
    }

    public String getVerificationMessage() {

        return driver.findElement(
        By.xpath(
        LocatorReader.getLocator(
        "forgot_verification_text")))
        .getText();
    }
}