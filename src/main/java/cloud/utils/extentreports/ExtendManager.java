//package cloud.utils.extentreports;
//
//import com.aventstack.extentreports.ExtentReports;
//import com.aventstack.extentreports.reporter.ExtentSparkReporter;
//import org.testng.ITestContext;
//
//import java.text.SimpleDateFormat;
//import java.util.Date;
//
//public class ExtendManager {
//
//    private static ExtentReports extentReports;
//    private static final ThreadLocal<ITestContext> contextHolder = new ThreadLocal<>();
//
//    public static void setContext(ITestContext context) {
//        contextHolder.set(context);
//    }
//
//    public static ITestContext getContext() {
//        return contextHolder.get();
//    }
//
//    public synchronized static ExtentReports getExtentReports() {
//        if (extentReports == null) {
//
//            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
//            String reportPath = "./ExtentReports/ExtentReport_" + timestamp + ".html";
//
//            ExtentSparkReporter reporter = new ExtentSparkReporter(reportPath);
//
//            reporter.config().setReportName("Cloud Automation Test Report");
//            reporter.config().setDocumentTitle("Automation Execution Report");
//
//            extentReports = new ExtentReports();
//            extentReports.attachReporter(reporter);
//
//            extentReports.setSystemInfo("Framework", "Selenium Java TestNG");
//            extentReports.setSystemInfo("Author", "AnhTester");
//            extentReports.setSystemInfo("Environment", "Cloud Platform");
//        }
//        return extentReports;
//    }
//}
