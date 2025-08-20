package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage {
    private WebDriver driver;

    // Locators
    private By accountsOverviewHeader = By.xpath("//h1[contains(text(),'Accounts Overview')]");
    private By transactionsLink = By.linkText("Find Transactions");
    private By transferFundsLink = By.linkText("Transfer Funds");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isDashboardDisplayed() {
        return driver.findElement(accountsOverviewHeader).isDisplayed();
    }

    public TransactionsPage clickTransactions() {
        driver.findElement(transactionsLink).click();
        return new TransactionsPage(driver);
    }

   
}
