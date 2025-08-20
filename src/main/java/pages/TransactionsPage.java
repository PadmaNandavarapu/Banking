package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TransactionsPage {
    private WebDriver driver;

    private By transactionsHeader = By.xpath("//h1[contains(text(),'Find Transactions')]");

    public TransactionsPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isTransactionsPageDisplayed() {
        return driver.findElement(transactionsHeader).isDisplayed();
    }
}
