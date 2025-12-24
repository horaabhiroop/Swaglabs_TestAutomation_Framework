package reportfactory;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import utils.PropReader;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * ExtentReportSetup class to configure and create ExtentReports instance.
 */
public class ExtentReportSetup {
    static ExtentReports extentReports;

    public static ExtentReports setupExtentReport() {
        ExtentSparkReporter reporter = new ExtentSparkReporter(getReportPath());
        extentReports = new ExtentReports();
        extentReports.attachReporter(reporter);

        reporter.config().setDocumentTitle("Swag_Labs_Automation_Report");
        reporter.config().setTheme(Theme.DARK);
        reporter.config().setReportName("SwagLabs Automation Execution Report");
        extentReports.setSystemInfo("Executed On Environment: ", PropReader.getProperty("appUrl"));
        extentReports.setSystemInfo("Executed On Browser: ", PropReader.getProperty("browser"));
        extentReports.setSystemInfo("Executed On OS: ", System.getProperty("os.name"));
        extentReports.setSystemInfo("Executed By User: ", System.getProperty("user.name"));
        return extentReports;
    }


    private static String getReportPath() {
        SimpleDateFormat format = new SimpleDateFormat("dd-MM-yyyy HH-mm-ss");
        Date date = new Date();
        String actualDate = format.format(date);
        return System.getProperty("user.dir") + "\\Reports\\ExecutionReport_" + actualDate + ".html";
    }
}
