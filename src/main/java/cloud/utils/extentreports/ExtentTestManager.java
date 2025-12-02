//package cloud.utils.extentreports;
//
//import com.aventstack.extentreports.*;
//import com.aventstack.extentreports.MediaEntityBuilder;
//import org.openqa.selenium.*;
//import org.testng.ITestContext;
//
//import java.util.HashMap;
//import java.util.Map;
//
//public class ExtentTestManager {
//
//    private static final Map<Integer, ExtentTest> testMap = new HashMap<>();
//    private static final ExtentReports extent = ExtendManager.getExtentReports();
//
//    public static ExtentTest getTest() {
//        return testMap.get((int) Thread.currentThread().getId());
//    }
//
//    public static synchronized ExtentTest saveToReport(String testName, String desc) {
//        ExtentTest test = extent.createTest(testName, desc);
//        testMap.put((int) Thread.currentThread().getId(), test);
//        return test;
//    }
//
//    private static WebDriver getDriver() {
//        ITestContext ctx = ExtendManager.getContext();
//        return ctx == null ? null : (WebDriver) ctx.getAttribute("WebDriver");
//    }
//
//    public static void addScreenShot(Status status, String message) {
//        WebDriver driver = getDriver();
//        if (driver == null) return;
//
//        String base64 = "data:image/png;base64," +
//                ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
//
//        getTest().log(status, message,
//                MediaEntityBuilder.createScreenCaptureFromBase64String(base64).build());
//    }
//
//    public static void logMessage(String msg) {
//        getTest().log(Status.INFO, msg);
//    }
//
//    public static void logMessage(Status status, String msg) {
//        getTest().log(status, msg);
//    }
//}
