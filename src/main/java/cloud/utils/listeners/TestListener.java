//package cloud.utils.listeners;
//
//import cloud.components.CloudComponentFactory;
//import cloud.utils.helper.CaptureHelpers;
//import cloud.utils.logs.Log;
//import org.slf4j.LoggerFactory;
//import org.testng.ITestContext;
//import org.testng.ITestListener;
//import org.testng.ITestResult;
//import org.testng.log4testng.Logger;
//
//public class TestListener implements ITestListener {
//
//    @Override
//    public void onFinish(ITestContext result) {
//        Log.info("Đây là đoạn kết thúc auto test");
//    }
//
//    @Override
//    public void onStart(ITestContext result) {
//        Log.info("Đây là đoạn khởi động auto test");
//    }
//
//    @Override
//    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
//        Log.info("Đây là test case bị fail có phần trăm pass: " + result.getName());
//    }
//
//    @Override
//    public void onTestFailure(ITestResult result) {
//        Log.error("Đây là test case bị fail: " + result.getName());
//        //Chụp màn hình khi test case bị Fail
//        try {
//            CaptureHelpers.captureScreenshot(CloudComponentFactory.getDriver(), result.getName());
//        } catch (Exception e) {
//            Log.error("Exception while taking screenshot " + e.getMessage());
//        }
//    }
//
//    @Override
//    public void onTestSkipped(ITestResult result) {
//        Log.info("Đây là test case bị bỏ qua: " + result.getName());
//
//    }
//
//    @Override
//    public void onTestStart(ITestResult result) {
//
//    }
//
//    @Override
//    public void onTestSuccess(ITestResult result) {
//        Log.info("Đây là test case chạy thành công: " + result.getName());
//
//    }
//}