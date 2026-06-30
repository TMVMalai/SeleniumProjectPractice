package utils;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.relevantcodes.extentreports.LogStatus;
public class Logger extends ListnerImplementation {

    public static void logPassed(String msg, String expected, String actual) {
        extentTest.log(LogStatus.PASS,
                msg + "<br><b>Expected</b> : "+expected +" <b>Actual</b>: "+actual);
    }

    public static void logPassed(String msg, int expected, int actual) {
        extentTest.log(LogStatus.PASS,
                msg + "<br><b>Expected</b> : "+expected +" <b>Actual</b>: "+actual);
    }

    public static void logPassed(String msg, List<String> expected, List<String> actual) {
        extentTest.log(LogStatus.PASS, msg);
    }

    public static void logPassed(String msg, Set<String> expected, Set<String> actual) {
        extentTest.log(LogStatus.PASS, msg);
    }

    public static void logFailed(String msg, String expected, String actual) {
        extentTest.log(LogStatus.SKIP,
                msg + "<br><b>Expected</b> : "+expected +" <b>Actual</b>: "+actual);
    }

    public static void logFailed(String msg, int expected, int actual) {
        extentTest.log(LogStatus.SKIP,
                msg + "<br><b>Expected</b> : "+expected +" <b>Actual</b>: "+actual);
    }

    public static void logFailed(String msg, List<String> expected, List<String> actual) {
        extentTest.log(LogStatus.FAIL, msg);
    }

    public static void logFailed(String msg, Set<String> expected, Set<String> actual) {
        extentTest.log(LogStatus.FAIL,
                msg + "<br><b>Expected</b> : "+expected +" <b>Actual</b>: "+actual);
    }

    public static <K, V> void logPassed(String msg, Map<K, V> expected, Object actual) {
        extentTest.log(LogStatus.PASS, msg);
    }

    public static <K, V> void logFailed(String msg, Map<K, V> expected, Object actual) {
        extentTest.log(LogStatus.FAIL, msg);
    }

    public static void logInfo(String message) {
        extentTest.log(LogStatus.INFO, message);
    }

    public static void logPassed(String message) {
        extentTest.log(LogStatus.PASS, message);
    }

    public static void logFailed(String message) {
        extentTest.log(LogStatus.FAIL, message);
    }
}
