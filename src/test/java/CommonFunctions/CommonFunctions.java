package CommonFunctions;

import utils.UtilityClass;
import org.testng.annotations.AfterMethod;

public class CommonFunctions extends UtilityClass {

    public void LoginSetup(String url){
        driver = initialization();
        driver.get(url);
    }

    @AfterMethod
    public void driverClose(){
        driver.close();
        driver.quit();
    }
}
