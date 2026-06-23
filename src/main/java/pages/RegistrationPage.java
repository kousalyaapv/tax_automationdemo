package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import utilities.LocatorReader;
import utilities.WaitUtils;

public class RegistrationPage {

    WebDriver driver;

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterFirstName(String firstName) {
        driver.findElement(By.xpath(
        LocatorReader.getLocator("reg_firstname")))
        .sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        driver.findElement(By.xpath(
        LocatorReader.getLocator("reg_lastname")))
        .sendKeys(lastName);
    }

    public void enterEmail(String email) {
        driver.findElement(By.xpath(
        LocatorReader.getLocator("reg_email")))
        .sendKeys(email);
    }

    public void enterPassword(String password) {
        driver.findElement(By.xpath(
        LocatorReader.getLocator("reg_password")))
        .sendKeys(password);
    }

    public void enterCellPhone(String phone) {
        driver.findElement(By.xpath(
        LocatorReader.getLocator("reg_cellphone")))
        .sendKeys(phone);
    }

    public void enterWorkPhone(String phone) {
        driver.findElement(By.xpath(
        LocatorReader.getLocator("reg_workphone")))
        .sendKeys(phone);
    }

    public void enterExtension(String extension) {
        driver.findElement(By.xpath(
        LocatorReader.getLocator("reg_extension")))
        .sendKeys(extension);
        
    }
    
    public void selectHearAboutUs(String option) {

        Select hearAboutUs = new Select(

            driver.findElement(
            By.xpath(
            LocatorReader.getLocator("reg_hear_about_us")))

        );

        hearAboutUs.selectByVisibleText(option);
    }

    public void clickCommunicationCheckbox() {

        WaitUtils
        .waitForElementToBeClickable(
                driver,
                LocatorReader.getLocator(
                        "reg_communication_checkbox"))
        .click();
    }

    public void clickTermsCheckbox() {

        WaitUtils
        .waitForElementToBeClickable(
                driver,
                LocatorReader.getLocator(
                        "reg_terms_checkbox"))
        .click();
    }

    public void clickRegister() {
        driver.findElement(By.xpath(
        LocatorReader.getLocator("reg_register_button")))
        .click();
    }
    public void closePopup() {

        WebDriverWait wait =
            new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath(
                    LocatorReader.getLocator("popup_close"))))
            .click();
    }
    public boolean isDashboardLogoDisplayed() {

        WebDriverWait wait =
            new WebDriverWait(driver, Duration.ofSeconds(20));

        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath(
                    LocatorReader.getLocator("dashboard_logo"))))
            .isDisplayed();
    }

}