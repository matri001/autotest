package cloud.poms;

import cloud.components.CloudComponentFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import static org.openqa.selenium.By.xpath;

public class PageManageClients {
    private final CloudComponentFactory factory;

    private final WebDriver driver;

    public By menuProject = By.xpath("//span[contains(text(),'Projects')]");

    public By AddNew = By.xpath("//div[@class='card-header-right']//a[normalize-space(string(.)) = 'Add New']");

    public By inputFirstname = By.xpath("//input[@placeholder='First Name']");

    public By inputLastname = By.xpath("//input[@placeholder='Last Name']");

    public By inputPassword = By.xpath("//input[@placeholder='Password']");

    public By inputPhone = By.xpath("//input[@placeholder='Contact Number']");

    public By inputEmail = By.xpath("//input[@placeholder='Email']");

    public By DropDowngender = By.xpath("//span[contains(text(),'Male')]");

    public By ValueDropdown = By.xpath("//span[@class ='select2-results']//descendant::li[contains(text(),'Male')]");

    public By inputUsername = By.xpath("//input[@placeholder='Username']");

    public By btnSave = By.xpath("//div[@class='card-footer text-right']//button[@type='submit']");

    public By importfile = By.xpath("//input[@type='file' and @name='file']");

    public By inputTitle = By.xpath("//input[@placeholder='Title']");

    public By inputDropdownClient = By.xpath("//span[@class = 'selection']//child::span[contains(text(),'Client')]");

    public By ValueDropdownClient = By.xpath("//span[@class ='select2-results']//descendant::li[contains(text(),'First Last')]");

    public By ValueDropdownClient2 = By.xpath("//span[@class ='select2-search select2-search--dropdown']/input[@role = 'searchbox']");

    public By inputEstimatedHour= By.xpath("//input[@placeholder='Estimated Hour']");

    public By inputPriority = By.xpath("//span[@class = 'selection']//child::span[contains(text(),'Priority')]");

    public By ValueDropdownPriority = By.xpath("//span[@class ='select2-results']//descendant::li[contains(text(),'High')]");

    private By HeaderPage = xpath("//li[contains(text(),'Manage Clients')]");

    private  String expectedTitle = "Manage Clients 123 ";

    public PageManageClients(CloudComponentFactory factory) {
        this.factory = factory;
        this.driver = factory.getDriver();
    }

    public void OpenManageClient() throws InterruptedException {
        factory.CloudButton.ClickCategory("Manage Clients");
        //Assert.assertTrue(helper.verifyUrl(url, true), "URL is not correct");
        Assert.assertTrue(factory.verify.VerifyElementText(HeaderPage, expectedTitle), "Not in Manage Clients page ");
    }

    public void addClient() {

    }
}
