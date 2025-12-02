package cloud.components;

import org.openqa.selenium.WebDriver;

public class CloudHeader {
    private WebDriver driver;

    public CloudHeader(WebDriver driver) {
        this.driver = driver;
    }

    public void clickUserMenu() {
        System.out.println("Clicked on user menu.");
    }
}
