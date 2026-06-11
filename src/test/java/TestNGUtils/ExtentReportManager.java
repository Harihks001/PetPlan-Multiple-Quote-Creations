package TestNGUtils;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.openqa.selenium.*;
import org.testng.*;

import java.awt.*;
import java.io.File;
import java.lang.reflect.Field;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ExtentReportManager implements ITestListener {

    private static int totalTests = 0;
    private static int passedTests = 0;
    private static long suiteStartTime;

    // Thread-safe (important for DataProvider)
    private static final ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();
    String repName;
    private ExtentReports extent;

    // Start Report
    public void onStart(ITestContext context) {

        suiteStartTime = System.currentTimeMillis();  //start timing

        // Report Name capturing
        String timeStamp = new SimpleDateFormat("yyyy.MM.dd_HH.mm.ss").format(new Date());
        repName = "Test-Report-" + timeStamp + ".html";
        String reportPath = System.getProperty("user.dir") + "\\reports\\" + repName;
        ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
        // Setting report Theme and Title
        spark.config().setDocumentTitle("Automation Report");
        spark.config().setReportName("PetPlan Policy Creation");
        spark.config().setTheme(Theme.DARK);

        // Capturing the details that need to be shown in your Reports
        extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("User", System.getProperty("user.name"));
        extent.setSystemInfo("Environment", "QA");

        File folder = new File(System.getProperty("user.dir") + "\\reports"); // ensure folder
        if (!folder.exists()) {
            boolean created = folder.mkdirs();
            if (!created) {
                System.out.println("Failed to create reports folder");
            }
        }

    }

    // Create test per DataProvider execution
    public void onTestStart(ITestResult result) {
        totalTests++;// start counting number of tests

        int row = 0;
        if (result.getParameters().length > 0) {
            row = (int) result.getParameters()[0];  //get row number
        }

        String className = result.getTestClass().getRealClass().getSimpleName();
        ExtentTest test = extent.createTest(className + " [" + row + "]");
        extentTest.set(test);
    }

    // PASS
    public void onTestSuccess(ITestResult result) {
        passedTests++;  // count only passed
        extentTest.get().log(Status.PASS, "Test Passed");
    }

    // FAIL
    public void onTestFailure(ITestResult result) {

        extentTest.get().fail("Test Failed");
        extentTest.get().fail(result.getThrowable());
        // Get screenshot from test (NOT driver)
        String base64 = (String) result.getAttribute("screenshot");
        if (base64 != null) {
            extentTest.get().fail(
                    "Failure Screenshot",
                    MediaEntityBuilder.createScreenCaptureFromBase64String(base64).build()
            );
        } else {
            extentTest.get().fail("Screenshot not available");
        }
    }

    // SKIP
    public void onTestSkipped(ITestResult result) {

        extentTest.get().log(Status.SKIP, "Test Skipped");
        extentTest.get().log(Status.INFO, result.getThrowable());
    }

    // End report
    public void onFinish(ITestContext context) {

        //automation runtime calculation
        long suiteEndTime = System.currentTimeMillis();
        long executionTimeMs = suiteEndTime - suiteStartTime;
        double executionTimeMinutes = executionTimeMs / (1000.0 * 60);// convert to minutes

        //Time saving calculation
        int manualTimePerTest = 5; // minutes
        double totalManualTime = passedTests * manualTimePerTest;
        double totalTimeSaved = totalManualTime - executionTimeMinutes;

        if (passedTests > 0 && totalTimeSaved > 0) {

            extent.setSystemInfo("Total Tests Executed", String.valueOf(totalTests));
            extent.setSystemInfo("Passed Tests", String.valueOf(passedTests));
            extent.setSystemInfo("Manual Time (Estimated)", totalManualTime + " mins");
            extent.setSystemInfo("Automation Execution Time",
                    String.format("%.2f mins", executionTimeMinutes));
            extent.setSystemInfo("Total Time Saved",
                    String.format("%.2f mins", totalTimeSaved));
        } else {
            extent.setSystemInfo("Total Time Saved",
                    "0 mins (No successful automation or no savings)");
        }

        extent.flush();
        // Auto open report
        try {
            String path = System.getProperty("user.dir") + "\\reports\\" + repName;
            Desktop.getDesktop().browse(new File(path).toURI());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Get driver from BaseClass
    private WebDriver getDriver(ITestResult result) {

        try {
            Object testClass = result.getInstance();

            Field field = testClass.getClass().getSuperclass().getDeclaredField("driver");

            field.setAccessible(true);

            return (WebDriver) field.get(testClass);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return null;
        }
    }
}
