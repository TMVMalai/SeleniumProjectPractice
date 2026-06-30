package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.DevTools;

import org.openqa.selenium.devtools.v137.network.Network;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Properties;

import static org.testng.Assert.assertEquals;

public class UtilityClass {

    public static WebDriver driver;
    public static Properties prop;
    public static WebDriver initialization(){
        prop = new Properties();
        String propath = "/Users/thirumalaivasanperumal/eclipse-workspace/SeleniumProjectPractice/src/main/resources/data.properties";
        try (FileInputStream fis = new FileInputStream(propath)) {
            prop.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
        }
        String downloadPath = System.getProperty("user.dir") + "/downloads";
        String browserChoice = prop.getProperty("browser");
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("download.default_directory", downloadPath);
        prefs.put("download.prompt_for_download", false);
        prefs.put("plugins.always_open_pdf_externally", true);

        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("prefs", prefs);
        switch (browserChoice.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                options.addArguments(String.valueOf(PageLoadStrategy.EAGER));
                driver = new ChromeDriver(options);
                break;
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                break;
            case "edge":
                WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver();
                break;
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.manage().window().maximize();
        return driver;
    }

    public static String getDateTime(){
        LocalDateTime date = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH-mm");
        String dateTime = date.format(formatter);
        return dateTime;
    }

    public static String takeScreenShot(String screenShotName){
        File file = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String src = "./ScreenShots/"+screenShotName +"_"+ getDateTime()+".png";
        File dest = new File(src);
        try {
            FileUtils.copyFile(file, dest);
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return src;
    }

    public static void setImplicitWait(WebElement element ,int timeout){
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(timeout));
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public static boolean isFileDownloaded(String downloadPath, String fileName){
        File folder = new File(downloadPath);
        File[] files = folder.listFiles();
        if(files==null){
            return false;
        }
        for(File file : files){
            if(file.getName().equals(fileName)){
                return true;
            }

        }
        return false;
    }

}
