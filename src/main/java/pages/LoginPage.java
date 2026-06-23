package pages;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utilities.LocatorReader;


public class LoginPage {


    WebDriver driver;


    public LoginPage(WebDriver driver) {

        this.driver = driver;

    }



    public void enterEmail(String email) {


        driver.findElement(
        By.xpath(
        LocatorReader.getLocator("login_email")))
        .sendKeys(email);


    }



    public void enterPassword(String password) {


        driver.findElement(
        By.xpath(
        LocatorReader.getLocator("login_password")))
        .sendKeys(password);


    }



    public void clickLogin() {


        driver.findElement(
        By.xpath(
        LocatorReader.getLocator("login_button")))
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
            new WebDriverWait(driver, Duration.ofSeconds(10));

        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath(
                    LocatorReader.getLocator("dashboard_logo"))))
            .isDisplayed();
    }


}