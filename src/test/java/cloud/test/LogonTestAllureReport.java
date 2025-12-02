package cloud.test;

import cloud.base.ACloudScript;
import cloud.utils.helper.StepHelper;
import io.qameta.allure.*;
import org.testng.annotations.Test;

@Epic("Auth")
@Feature("Login")
public class LogonTestAllureReport extends ACloudScript {

    @Test(description = "Demo login success (Allure)")
    @Description("Verify login works")
    public void loginSuccess() {

        StepHelper.step("Open login page");
        pageLogin.open();

        StepHelper.step("Enter credentials");
        pageLogin.inputUsername("admin");
        pageLogin.inputPassword("123456");

        StepHelper.step("Click login");
        pageLogin.clickLoginButton();
        pageLogin.VerifyLoginPage();
    }
}
