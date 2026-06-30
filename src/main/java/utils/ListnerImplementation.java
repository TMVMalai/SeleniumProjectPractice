package utils;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import static utils.UtilityClass.takeScreenShot;

public class ListnerImplementation implements ITestListener, ISuiteListener {
    public static ExtentReports reports;
    public static ExtentTest extentTest;

    @Override
    public void onStart(ISuite isuite){
        reports = new ExtentReports("./reports/"+isuite.getName()+ new UtilityClass().getDateTime()+".html");
        System.out.println(isuite.getName()+ "has started its execution");
    }

    @Override
    public void onTestStart(ITestResult result){
        extentTest = reports.startTest(result.getMethod().getMethodName());
        System.out.println(result.getName()+" Has Started its execution");
    }

    @Override
    public void onTestSuccess(ITestResult result){
        extentTest.log(LogStatus.PASS,result.getName()+" Has Successfully executed");
      //  extentTest.log(LogStatus.INFO,extentTest.addScreenCapture(takeScreenShot(result)));
    }

    @Override
    public void onTestFailure(ITestResult result){
        extentTest.log(LogStatus.FAIL,result.getName()+" Has been failed");
        extentTest.log(LogStatus.INFO,extentTest.addScreenCapture(takeScreenShot(result.getName())));
    }

    @Override
    public void onTestSkipped(ITestResult result){
        extentTest.log(LogStatus.SKIP,result.getName()+ "has been skipped it is re-executing again");
    }

    @Override
    public void onFinish(ISuite suite){
        reports.endTest(extentTest);
        reports.flush();
    }
}
