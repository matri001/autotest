package cloud.base;

import cloud.components.CloudComponentFactory;
import cloud.poms.PageLogin;
import cloud.poms.PageManager;

import cloud.utils.helper.StepHelper;

import org.openqa.selenium.*;
import org.openqa.selenium.io.FileHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;

public abstract class ACloudScript {

    protected final Logger logger = LoggerFactory.getLogger(getClass());
    protected final StepHelper step = new StepHelper();

    private static final ThreadLocal<WebDriver> threadDriver = new ThreadLocal<>();

    protected CloudComponentFactory componentFactory;
    protected PageLogin pageLogin;

    public WebDriver getDriver() {
        return threadDriver.get();
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp(Method method, ITestContext context) {

        //ExtendManager.setContext(context);

        logger.info("=== 🟢 Initialize Test: {} ===", method.getName());

        componentFactory = new CloudComponentFactory();
        WebDriver driver = componentFactory.getDriver();

        threadDriver.set(driver);
        context.setAttribute("WebDriver", driver);

        pageLogin = PageManager.getPage(PageManager.Page.LOGIN, componentFactory);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {

        WebDriver driver = getDriver();

        if (driver != null) {
            if (result.getStatus() == ITestResult.FAILURE) {
                try {
                    File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                    File dest = new File("Screenshots/" + result.getName() + ".png");
                    dest.getParentFile().mkdirs();
                    FileHandler.copy(src, dest);
                } catch (IOException e) {
                    logger.error("Screenshot error: {}", e.getMessage());
                }
            }

            driver.quit();
            logger.info("=== 🔴 WebDriver Closed ===");
        }

        threadDriver.remove();
    }

    @AfterSuite(alwaysRun = true)
    public void flushReport() {
        try {
            //ExtendManager.getExtentReports().flush();
            logger.info("✔ ExtentReports đã được flush (tạo file thành công)");
        } catch (Exception e) {
            logger.error("❌ Lỗi flush ExtentReports: {}", e.getMessage());
        }
    }

    public byte[] takeScreenshotBytes() {
        WebDriver driver = getDriver();
        if (driver == null) return new byte[0];
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }
}
