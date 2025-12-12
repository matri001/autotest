package cloud.components;

import cloud.utils.helper.VerifyHelper;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.util.HashMap;
import java.util.Map;

public class CloudComponentFactory {
    private WebDriver driver;

    public CloudHeader cloudHeader;
    public CloudTextField tfd;
    public VerifyHelper verify;
    public CloudButton CloudButton;

    public CloudComponentFactory() {
        initDriver("chrome");    // default chrome
        initComponents();
    }

    public CloudComponentFactory(String browser) {
        initDriver(browser);
        initComponents();
    }

    private void initDriver(String browser) {
        switch (browser.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver(getChromeOptions());
                break;

            case "edge":
                WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver(getEdgeOptions());
                break;

            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver(getFirefoxOptions());
                break;

            default:
                throw new RuntimeException("Browser không hỗ trợ: " + browser);
        }

        driver.manage().window().maximize();
    }

    // ====== Init components ======
    private void initComponents() {
        this.cloudHeader = new CloudHeader(driver);
        this.tfd = new CloudTextField(driver);
        this.verify = new VerifyHelper(driver);
        this.CloudButton = new CloudButton(driver);
    }

    // ====== OPTIONS ======
    private ChromeOptions getChromeOptions() {
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.default_content_setting_values.notifications", 2);
        options.setExperimentalOption("prefs", prefs);
        options.addArguments("--incognito");
        options.addArguments("--disable-extensions");
        options.addArguments("--disable-infobars");
        return options;
    }

    private EdgeOptions getEdgeOptions() {
        EdgeOptions options = new EdgeOptions();
        options.addArguments("--inprivate");
        return options;
    }

    private FirefoxOptions getFirefoxOptions() {
        FirefoxOptions options = new FirefoxOptions();
        options.addPreference("dom.webnotifications.enabled", false);
        return options;
    }

    public WebDriver getDriver() {
        return driver;
    }
}
