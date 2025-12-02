package cloud.components;

import cloud.utils.helper.VerifyHelper;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.HashMap;
import java.util.Map;

public class CloudComponentFactory {
    private static WebDriver driver;
    public CloudHeader cloudHeader;
    public CloudTextField tfd;
    public VerifyHelper verify;
    public CloudBtn CloudBtn;

    public CloudComponentFactory() {
        WebDriverManager.chromedriver().setup();

        // === Chrome Options ===
        ChromeOptions options = new ChromeOptions();

        // Disable password manager
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);

        // Disable notification popup
        prefs.put("profile.default_content_setting_values.notifications", 2);

        options.setExperimentalOption("prefs", prefs);

        // Incognito Mode
        options.addArguments("--incognito");

        // Disable extensions + infobars
        options.addArguments("--disable-infobars");
        options.addArguments("--disable-extensions");

        // Tạo driver
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();

        // ===== Init Components =====
        cloudHeader = new CloudHeader(driver);
        tfd = new CloudTextField(driver);
        verify = new VerifyHelper(driver);
        CloudBtn = new CloudBtn(driver);

    }

    public WebDriver getDriver() {
        return driver;
    }
}
