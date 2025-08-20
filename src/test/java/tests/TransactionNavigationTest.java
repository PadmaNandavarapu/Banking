package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.DashboardPage;
import pages.TransactionsPage;

public class TransactionNavigationTest extends BaseTest {

    @Test
    public void testTransactionNavigation() {
        LoginPage loginPage = new LoginPage(driver);

        DashboardPage dashboardPage = loginPage
                .enterUsername("john")
                .enterPassword("demo")
                .clickLogin();

        TransactionsPage transactionsPage = dashboardPage.clickTransactions();

        Assert.assertTrue(transactionsPage.isTransactionsPageDisplayed(),
                "Transactions page was not displayed!");
    }
}
