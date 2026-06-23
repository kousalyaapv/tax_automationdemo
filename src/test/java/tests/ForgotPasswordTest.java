package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.ForgotPasswordPage;
import utilities.ConfigReader;
import utilities.Log;
import utilities.TestDataReader;

public class ForgotPasswordTest extends BaseClass {

    @Test
    public void forgotPasswordTest() {

        Log.info("Forgot Password Test Started");

        driver.get(
        ConfigReader.getProperty(
                "forgot_password_url"));

        ForgotPasswordPage forgot =
                new ForgotPasswordPage(driver);

        forgot.enterEmail(
        TestDataReader.getData(
                "forgot_email"));

        forgot.clickSendCode();String actualMessage =
                forgot.getVerificationMessage();

        Assert.assertTrue(
                actualMessage.contains(
                        "verification code"));

        Assert.fail("Verification code not received");
        
    }
}