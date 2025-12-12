package cloud.components;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CloudButton {
    private WebDriver driver;

    public CloudButton(WebDriver driver) {
        this.driver = driver;
    }

    public void ClickCategory(String TextName) {
        WebElement ClickCategory = driver.findElement(By.xpath("//span[normalize-space()='"+TextName+"']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", ClickCategory);
        ClickCategory.click();
    }
}
