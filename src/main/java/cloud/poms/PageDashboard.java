package cloud.poms;

import cloud.components.CloudComponentFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class PageDashboard {
    private final WebDriver driver;

    private final By LoginLogo = By.xpath("//a[@class='b-brand']//img[@class='logo logo-lg']");

    public PageDashboard(CloudComponentFactory factory) {
        this.driver = factory.getDriver();
    }

    public boolean isLoaded() {
        return driver.getTitle().contains("Dashboard");
    }

    public boolean ChekcDashboardLogo() throws InterruptedException {
        Thread.sleep(5000);
        Assert.assertTrue(driver.findElement(LoginLogo).isDisplayed(), "Dashboard logo is not displayed.");
        return true;
    }

    public void OpenMenu(String MenuName) {
        WebElement ClickMenu = driver.findElement(By.xpath("//span[normalize-space()='"+MenuName+"']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", ClickMenu);
        ClickMenu.click();
    }

    public void waitForDashboardToLoad() {
        
    }
}
