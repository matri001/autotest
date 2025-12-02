//package cloud.utils.listeners;
//
//import cloud.utils.extentreports.ExtendManager;
//import cloud.utils.extentreports.ExtentTestManager;
//import cloud.utils.helper.CaptureHelpers;
//import cloud.utils.logs.Log;
//
//import com.aventstack.extentreports.Status;
//import org.testng.*;
//
//public class ReportListener implements ITestListener {
//
//    @Override
//    public void onStart(ITestContext context) {
//        Log.info("=== START TEST SUITE: " + context.getName() + " ===");
//
//        try {
//            CaptureHelpers.startRecord(context.getName());
//        } catch (Exception e) {
//            Log.error("Record start error: " + e.getMessage());
//        }
//    }
//
//    @Override
//    public void onFinish(ITestContext context) {
//        Log.info("=== END TEST SUITE: " + context.getName() + " ===");
//        CaptureHelpers.stopRecord();
//        //ExtendManager.getExtentReports().flush();
//    }
//
//    @Override
//    public void onTestStart(ITestResult result) {
//        ExtentTestManager.saveToReport(result.getName(), result.getMethod().getDescription());
//        Log.info(result.getName() + " test is starting...");
//    }
//
//    @Override
//    public void onTestSuccess(ITestResult result) {
//        Log.info(result.getName() + " PASSED");
//        //ExtentTestManager.logMessage(Status.PASS, result.getName());
//    }
//
//    @Override
//    public void onTestFailure(ITestResult result) {
//        Log.error(result.getName() + " FAILED");
//        ExtentTestManager.addScreenShot(Status.FAIL, result.getName());
//        ExtentTestManager.logMessage(Status.FAIL, result.getThrowable().toString());
//    }
//
//    @Override
//    public void onTestSkipped(ITestResult result) {
//        Log.warn(result.getName() + " SKIPPED");
//        ExtentTestManager.logMessage(Status.SKIP, result.getName());
//    }
//}
