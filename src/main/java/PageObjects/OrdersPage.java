package PageObjects;

import AbstractComponents.AbstractComp;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class OrdersPage extends AbstractComp {
    WebDriver driver;

    public OrdersPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css="tr td:nth-child(3)")
    List<WebElement> OrderProductName;

    @FindBy(css="li.totalRow button")
    WebElement checkoutBtn;

    public Boolean verifyOrderDisplay(String productName){
        boolean matchfound = OrderProductName.stream().anyMatch(cartprod -> cartprod.getText().equalsIgnoreCase("ZARA COAT 3"));
        return matchfound;
    }
}
