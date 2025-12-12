package cloud.test;

import cloud.base.ACloudScript;
import cloud.poms.PageDashboard;
import cloud.poms.PageLogin;
import cloud.poms.PageManageClients;
import cloud.poms.PageManager;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

public class LogonTest extends ACloudScript {

    @Test
    public void testLogin() throws InterruptedException {
        PageLogin _plogin = PageManager.getPage(PageManager.Page.LOGIN, componentFactory);
        PageDashboard _pDashboard = PageManager.getPage(PageManager.Page.DASHBOARD, componentFactory);

        logger.info("Step {}: Open login page", step.start());
        _plogin.open();

        logger.info("Step {}: Input credentials", step.next());
        _plogin.login("admin_example", "123456");

        logger.info("Step {}: Verify login success", step.next());
        Assert.assertTrue(_pDashboard.ChekcDashboardLogo(), "Failed: Home page loaded failed");
        _pDashboard.OpenMenu("Manage Clients");

    }

    @Test
    public void test() throws InterruptedException {
        PageLogin _plogin = PageManager.getPage(PageManager.Page.LOGIN, componentFactory);
        PageDashboard _pDashboard = PageManager.getPage(PageManager.Page.DASHBOARD, componentFactory);
        PageManageClients _pMANAGECLIENTS = PageManager.getPage(PageManager.Page.MANAGECLIENTS, componentFactory);

        logger.info("Step {}: Open login page", step.start());
        _plogin.open();

        logger.info("Step {}: Input credentials", step.next());
        _plogin.login("admin_example", "123456");

        logger.info("Step {}: Verify login success", step.next());
        Assert.assertTrue(_pDashboard.ChekcDashboardLogo(), "Failed: Home page loaded failed");

        logger.info("Step {}: CLick on Page Manage Clients", step.next());
        //_pDashboard.OpenMenu("Manage Clients");

        _pMANAGECLIENTS.OpenManageClient();
        Thread.sleep(5000);
    }
}
