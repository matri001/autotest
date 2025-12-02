package cloud.poms;

import cloud.components.CloudComponentFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PageLogin {
    private final WebDriver driver;
    private final CloudComponentFactory factory;

    private final By usernameField = By.xpath("//input[@id='iusername']");
    private final By passwordField = By.xpath("//input[@id='ipassword']");
    private final By btnLogin      = By.xpath("//button[@type='submit']");

    public PageLogin(CloudComponentFactory factory) {
        this.factory = factory;
        this.driver = factory.getDriver();
    }

    public void inputUsername(String u) {
        driver.findElement(usernameField).clear();
        driver.findElement(usernameField).sendKeys(u);
    }

    public void inputPassword(String p) {
        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(p);
    }

    public void clickLoginButton() {
        driver.findElement(btnLogin).click();
    }

    public void open() {
        driver.get("https://hrm.anhtester.com/erp/login");
    }

    public void login(String user, String pass ) {
        factory.tfd.setValue(usernameField, user);
        factory.tfd.setValue(passwordField, pass);
        driver.findElement(btnLogin).click();
    }

    public void VerifyLoginPage() {
        String expectedTitle = "ERP - Login";
        String actualTitle = driver.getTitle();
        if (!actualTitle.equals(expectedTitle)) {
            throw new AssertionError("Login page title does not match. Expected: " + expectedTitle + ", but got: " + actualTitle);
        }
    }
}
