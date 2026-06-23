package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.ContactPage;
import utilities.ConfigReader;
import utilities.TestDataReader;

public class ContactTest extends BaseClass {

    @Test
    public void contactUsTest() throws InterruptedException {

        driver.get(
        ConfigReader.getProperty("contact_url"));

        ContactPage contact =
        new ContactPage(driver);

        contact.enterName(
        TestDataReader.getData("contact_name"));

        contact.enterEmail(
        TestDataReader.getData("contact_email"));

        contact.enterCompany(
        TestDataReader.getData("company_name"));

        contact.enterContactNumber(
        TestDataReader.getData("contact_number"));
        
        

        contact.enterExtension(
        TestDataReader.getData("contact_extension"));

        contact.selectFormType(
        TestDataReader.getData(
                        "contact_form_type"));
        
        
        contact.enterMessage(
        TestDataReader.getData("message"));

        System.out.println(
                "Please enter CAPTCHA manually in the browser.");

    
        contact.waitForCaptchaAndSubmit();

        Assert.assertEquals(
                contact.getSuccessMessage(),
                "Success",
                "Success message mismatch");
        
        System.out.println("Contact Form Submitted Successfully");
    }
}