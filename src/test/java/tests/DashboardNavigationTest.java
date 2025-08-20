package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.DashboardPage;

public class DashboardNavigationTest extends BaseTest {

    @Test
    public void testDashboardNavigation() {
        DashboardPage dashboardPage = new LoginPage(driver)
                .enterUsername("john")
                .enterPassword("demo")
                .clickLogin();

        Assert.assertTrue(dashboardPage.isDashboardDisplayed(),
                "Dashboard page was not displayed after login!");
    }
}
