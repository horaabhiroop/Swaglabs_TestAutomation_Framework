package utils;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import driverfactory.DriverFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import reportfactory.ExtentFactory;


/**
 * ReportUtil class provides utility methods for logging messages and adding screenshots to ExtentReports.
 */
public class ReportUtil {

    public static void addScreenshot(String msg) {
        String base64Img = "data:image/png;base64," +
                ((TakesScreenshot) DriverFactory.getDriver()).getScreenshotAs(OutputType.BASE64);
        ExtentFactory.getInstance().getExtentTest().log(Status.INFO, msg, MediaEntityBuilder.createScreenCaptureFromBase64String(base64Img).build());
    }

    public static void logMessage(String msg) {
        ExtentFactory.getInstance().getExtentTest().log(Status.INFO, msg);
    }

}
