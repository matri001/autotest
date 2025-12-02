package cloud.utils.listeners;

import cloud.base.ACloudScript;
import io.qameta.allure.Allure;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.ByteArrayInputStream;

public class AllureListener implements ITestListener {

    @Override
    public void onStart(ITestContext context) {
        // no-op
    }

    @Override
    public void onFinish(ITestContext context) {
        // no-op
    }

    @Override
    public void onTestStart(ITestResult result) {
        // no-op
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        addTextAttachment("Test PASSED", result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {

        Object instance = result.getInstance();

        if (instance instanceof ACloudScript) {
            ACloudScript base = (ACloudScript) instance;

            try {
                // Screenshot
                byte[] screenshot = base.takeScreenshotBytes();
                if (screenshot != null && screenshot.length > 0) {
                    Allure.addAttachment(
                            "Failure Screenshot",
                            "image/png",
                            new ByteArrayInputStream(screenshot),
                            ".png"
                    );
                }

                // Page source
                try {
                    String html = base.getDriver().getPageSource();
                    if (html != null && !html.isEmpty()) {
                        Allure.addAttachment("Page Source", "text/html", html, ".html");
                    }
                } catch (Exception ignored) {}

                // Error message
                if (result.getThrowable() != null) {
                    addTextAttachment("Error Message", result.getThrowable().toString());
                }

            } catch (Exception e) {
                addTextAttachment("Listener Error", e.getMessage());
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        addTextAttachment("Test SKIPPED", result.getName());
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        // no-op
    }

    /** Utility method */
    private void addTextAttachment(String name, String message) {
        Allure.addAttachment(name, "text/plain",
                new ByteArrayInputStream(message.getBytes()), ".txt");
    }
}
