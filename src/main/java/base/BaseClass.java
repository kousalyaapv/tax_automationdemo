package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import utilities.ConfigReader;
import utilities.LocatorReader;


public class BaseClass {

    public WebDriver driver;


    @BeforeSuite
    public void loadFiles() {

        ConfigReader.loadConfig();
        

    }


    @BeforeMethod
    public void setup() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage()
              .timeouts()
              .implicitlyWait(Duration.ofSeconds(10));

    }


   @AfterMethod
    public void tearDown() {

       if(driver != null) {
           driver.quit();
       }   }

    }

//P}