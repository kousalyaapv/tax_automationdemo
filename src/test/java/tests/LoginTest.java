package tests;


import org.testng.Assert;
import org.testng.annotations.Test;



import base.BaseClass;
import pages.LoginPage;
import utilities.ConfigReader;
import utilities.TestDataReader;


public class LoginTest extends BaseClass {


    @Test
    public void loginTest() {


    	 

        driver.get(
        ConfigReader.getProperty("login_url"));


        LoginPage login =
        new LoginPage(driver);



        login.enterEmail(
        TestDataReader.getData("login_email"));



        login.enterPassword(
        TestDataReader.getData("login_password"));



        login.clickLogin();

        login.closePopup();

       
        Assert.assertTrue(
            login.isDashboardLogoDisplayed(),
            "Dashboard logo is not displayed. Login failed."
        );

        System.out.println("Login Test Completed");


    }


}