package cloud.components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CloudTextField {
    private WebDriver driver;

    public CloudTextField(WebDriver driver) {
        this.driver = driver;
    }

    public void setValue(By locator, String value) {
        driver.findElement(locator).clear();
        driver.findElement(locator).sendKeys(value);
    }
}
