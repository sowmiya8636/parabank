package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReport {

    static ExtentReports extent;

    public static ExtentReports getReportInstance() {

        String reportPath = System.getProperty("user.dir")
                + "/reports/ExtentReport.html";

        ExtentSparkReporter reporter =
                new ExtentSparkReporter(reportPath);

        reporter.config().setReportName("BankBot Automation Report");

        reporter.config().setDocumentTitle("Test Execution Report");

        extent = new ExtentReports();

        extent.attachReporter(reporter);

        extent.setSystemInfo("Project Name", "BankBot");

        extent.setSystemInfo("Tester", "Sowmiya");

        return extent;
    }
}