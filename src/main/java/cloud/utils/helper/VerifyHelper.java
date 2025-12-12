package cloud.utils.helper;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;


public class VerifyHelper {

    private WebDriver driver;

    public VerifyHelper(WebDriver driver) {
        this.driver = driver;
    }

    public void verifyTrue(boolean condition, String message) {
        Assert.assertTrue(condition, message);
    }

    public void verifyEquals(Object actual, Object expected, String message) {
        Assert.assertEquals(actual, expected, message);
    }

    public boolean VerifyElementText(By element, String expectedText) {
        System.out.println(element);
        return driver.findElement(element).getText().equals(expectedText);
    }
}
