package pages;

import java.awt.Robot;
import java.time.Duration;
import java.util.Scanner;

import javax.swing.JOptionPane;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import utilities.LocatorReader;
import utilities.WaitUtils;

public class ContactPage {

    WebDriver driver;

    public ContactPage(WebDriver driver) {

        this.driver = driver;
    }

    public void enterName(String name) {

        driver.findElement(
        By.xpath(
        LocatorReader.getLocator("contact_name")))
        .sendKeys(name);
    }

    public void enterEmail(String email) {

        driver.findElement(
        By.xpath(
        LocatorReader.getLocator("contact_email")))
        .sendKeys(email);
    }

    public void enterCompany(String company) {

        driver.findElement(
        By.xpath(
        LocatorReader.getLocator("contact_company")))
        .sendKeys(company);
    }

    public void enterContactNumber(String number) {

        driver.findElement(
        By.xpath(
        LocatorReader.getLocator("contact_number")))
        .sendKeys(number);
    }

    public void enterExtension(String ext) {

        driver.findElement(
        By.xpath(
        LocatorReader.getLocator("contact_extension")))
        .sendKeys(ext);
    }
    
    
    public void selectFormType(String formType) {

        Select select =new Select(WaitUtils.waitForElementToBeClickable(driver,
                                LocatorReader.getLocator(
                                        "contact_form_type")));

        select.selectByVisibleText(formType);
    }

    public void enterMessage(String message) {

        driver.findElement(
        By.xpath(
        LocatorReader.getLocator("contact_message")))
        .sendKeys(message);
        
    }
    
    
    public void waitForCaptchaAndSubmit() {
    System.out.println("Enter CAPTCHA and press Enter in console");

    new Scanner(System.in).nextLine();

    WebDriverWait wait =
            new WebDriverWait(driver, Duration.ofSeconds(20));

    wait.until(
            ExpectedConditions.elementToBeClickable(
                    By.xpath(
                            LocatorReader.getLocator("contact_submit"))))
            .click();
    }
    public String getSuccessMessage() {

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(30));

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath(
                                LocatorReader.getLocator(
                                        "contact_success_message"))))
                .getText();
    }
    }
    
