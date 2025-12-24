package listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import reportfactory.ExtentFactory;
import reportfactory.ExtentReportSetup;
import utils.ReportUtil;


/**
 * ReportListener class implements ITestListener to generate test reports using ExtentReports.
 */

public class ReportListener implements ITestListener {
    static ExtentReports extentReports;
    @Override
    public void onStart(ITestContext context) {
        try {
            extentReports = ExtentReportSetup.setupExtentReport();
        } catch (Exception e) {
            throw new IllegalStateException("Unable to create ExtentReports object: " + e.getMessage());
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        extentReports.flush();
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest test = extentReports.createTest(result.getMethod().getMethodName());
        ExtentFactory.getInstance().setExtentTest(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentFactory.getInstance().getExtentTest().log(Status.PASS,
                "Test Case: " + result.getMethod().getMethodName() + " is Passed.");
        ExtentFactory.getInstance().removeExtentTest();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentFactory.getInstance().getExtentTest().log(Status.FAIL,
                "Test Case: " + result.getMethod().getMethodName() + " is Failed");
        ExtentFactory.getInstance().getExtentTest().log(Status.FAIL, result.getThrowable());
        try {
            ReportUtil.addScreenshot("Failure Screenshot");
            ExtentFactory.getInstance().removeExtentTest();
        } catch (Exception e) {
            System.err.println("Unable to capture screenshot: " + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentFactory.getInstance().getExtentTest().log(Status.SKIP,
                "Test Case: " + result.getMethod().getMethodName() + " is Skipped");
        ExtentFactory.getInstance().removeExtentTest();

    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
    }

    @Override
    public void onTestFailedWithTimeout(ITestResult result) {
    }


}
