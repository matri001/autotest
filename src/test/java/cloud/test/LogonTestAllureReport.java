package cloud.test;

import cloud.base.ACloudScript;
import cloud.poms.PageDashboard;
import cloud.poms.PageLogin;
import cloud.poms.PageManager;
import cloud.utils.helper.StepHelper;
import io.qameta.allure.*;
import org.testng.annotations.Test;

@Epic("Auth")
@Feature("Login")
public class LogonTestAllureReport extends ACloudScript {

    @Test(description = "Demo login success (Allure)")
    @Description("Verify login works")
    public void loginSuccess() throws InterruptedException {

        PageLogin _plogin = PageManager.getPage(PageManager.Page.LOGIN, componentFactory);
        PageDashboard _pDashboard = PageManager.getPage(PageManager.Page.DASHBOARD, componentFactory);

        StepHelper.step("Open login page");
        _plogin.open();

        StepHelper.step("Enter credentials");
        _plogin.inputUsername("admin_example");
        _plogin.inputPassword("123456");

        StepHelper.step("Click login");
        _plogin.clickLoginButton();
        Thread.sleep(10000);
        _pDashboard.OpenMenu("Manage Clients");
        //_plogin.VerifyLoginPage();
    }
}
