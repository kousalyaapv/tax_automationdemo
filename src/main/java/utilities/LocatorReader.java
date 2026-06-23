package utilities;


import java.io.FileInputStream;
import java.util.Properties;


public class LocatorReader {


    static Properties prop;



    static {


        try {


            prop = new Properties();


            FileInputStream fis =
            new FileInputStream(
            "src/main/resources/xpath/XPath.properties");


            prop.load(fis);


        }
        catch(Exception e) {

            e.printStackTrace();

        }


    }



    public static String getLocator(String key) {


        return prop.getProperty(key);


    }


}