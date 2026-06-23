package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.RegistrationPage;
import utilities.ConfigReader;
import utilities.TestDataReader;

public class RegistrationTest extends BaseClass {
	
	
    @Test
    public void registrationTest() {

        driver.get(
        ConfigReader.getProperty("registration_url"));

        RegistrationPage reg =
        new RegistrationPage(driver);

        reg.enterFirstName(
        TestDataReader.getData("firstname"));

        reg.enterLastName(
        TestDataReader.getData("lastname"));

        reg.enterEmail(
        TestDataReader.getData("registration_email"));

        reg.enterPassword(
        TestDataReader.getData("registration_password"));

        reg.enterCellPhone(
        TestDataReader.getData("cellphone"));

        reg.enterWorkPhone(
        TestDataReader.getData("workphone"));

        reg.enterExtension(
        TestDataReader.getData("extension"));
        
        reg.selectHearAboutUs(
        TestDataReader.getData("hear_about_us"));

        reg.clickCommunicationCheckbox();

        reg.clickTermsCheckbox();
        
        reg.clickRegister();
        
        reg.closePopup();
        
        Assert.assertTrue(
        		reg.isDashboardLogoDisplayed(),
                "Dashboard logo is not displayed. Login failed."
            );

            
        System.out.println(
                "Registration Successful");
        

    }
}