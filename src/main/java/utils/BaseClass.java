package utils;

import com.relevantcodes.extentreports.LogStatus;
import org.openqa.selenium.WebElement;
import org.testng.asserts.SoftAssert;

import java.util.List;
import java.util.Map;
import java.util.Set;

import static utils.ListnerImplementation.extentTest;
import static utils.Logger.logFailed;
import static utils.Logger.logPassed;

public class BaseClass extends UtilityClass{

    static SoftAssert softAssert= new SoftAssert();

    public static void click(WebElement locator, String elementName) {
        try {
            locator.click();
            extentTest.log(LogStatus.INFO, "Clicked on " + elementName);
            extentTest.log(LogStatus.INFO, extentTest.addScreenCapture("." +
             takeScreenShot( elementName + " Click")));
        } catch (Exception e) {
            logFailed(e.toString());
            extentTest.log(LogStatus.UNKNOWN, "Failed to click on " + elementName);
            extentTest.log(LogStatus.INFO, extentTest.addScreenCapture("." +
             takeScreenShot(elementName + " Click")));
        }
    }
    public static void sendText(WebElement locator, String elementName) {
        try {
            locator.sendKeys(elementName);
            extentTest.log(LogStatus.INFO, "Text sent " + elementName);
            extentTest.log(LogStatus.INFO, extentTest.addScreenCapture("." +
                    takeScreenShot( elementName + " Click")));
        } catch (Exception e) {
            logFailed(e.toString());
            extentTest.log(LogStatus.UNKNOWN, "Failed to click on " + elementName);
            extentTest.log(LogStatus.INFO, extentTest.addScreenCapture("." +
                    takeScreenShot(elementName + " Click")));
        }
    }

    public static void assertEquals(String passMsg, String failMsg, int expected, int actual) {
        if (expected == actual) {
            logPassed(passMsg, String.valueOf(expected), String.valueOf(actual));
        } else {
            logFailed(failMsg, String.valueOf(expected), String.valueOf(actual));
        }
        softAssert.assertAll();
    }

    public static void assertEquals(String passMsg, String failMsg, char expected, char actual) {
        if (expected == actual) {
            logPassed(passMsg, String.valueOf(expected), String.valueOf(actual));
        } else {
            logFailed(failMsg, String.valueOf(expected), String.valueOf(actual));
        }
        softAssert.assertAll();
    }

    public static void assertEquals(String passMsg, String failMsg, boolean expected, boolean actual) {
        if (expected == actual) {
            extentTest.log(LogStatus.PASS, passMsg);
        } else {
            extentTest.log(LogStatus.FAIL, failMsg);
        }
        softAssert.assertAll();
    }

    public static <T> void assertEquals(String passMsg, String failMsg, List<T> expected, List<T> actual) {
        if (expected.equals(actual)) {
            logPassed(passMsg, expected.toString(), actual.toString());
        } else {
            logFailed(failMsg, expected.toString(), actual.toString());
        }
        softAssert.assertAll();
    }

    public static <T> void assertEquals(String passMsg, String failMsg, Set<T> expected, Set<T> actual) {
        if (expected.equals(actual)) {
            logPassed(passMsg, expected.toString(), actual.toString());
        } else {
            logFailed(failMsg, expected.toString(), actual.toString());
        }
        softAssert.assertAll();
    }

    public static <K, V> void assertEquals(String passMsg, String failMsg, Map<K, V> expected, Map<K, V> actual) {
        if (expected.equals(actual)) {
            logPassed(passMsg, expected.toString(), actual.toString());
        } else {
            logFailed(failMsg, expected.toString(), actual.toString());
        }
        softAssert.assertAll();
    }

    public static void assertEquals(String passMsg, String failMsg, String expected, String actual) {
        if (expected.equals(actual)) {
            logPassed(passMsg, expected, actual);
        } else {
            logFailed(failMsg, expected, actual);
        }
        softAssert.assertAll();
    }

    public static void assertContains(String passMsg, String failMsg, String expected, String actual) {
        if (expected.contains(actual)) {
            logPassed(passMsg, expected, actual);
        } else {
            logFailed(failMsg, expected, actual);
        }
        softAssert.assertAll();
    }

    public static void assertContains(String passMsg, String failMsg, Set<String> expected, Set<String> actual) {
        if (expected.contains(actual)) {
            logPassed(passMsg, expected, actual);
        } else {
            logFailed(failMsg, expected, actual);
        }
        softAssert.assertAll();
    }

    public static void assertNotContains(String passMsg, String failMsg, String expected, String actual) {

        if (!expected.contains(actual)) {
            logPassed(passMsg, expected, actual);
        } else {
            logFailed(failMsg, expected, actual);
        }
        softAssert.assertAll();

    }
}
