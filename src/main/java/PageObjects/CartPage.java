package PageObjects;

import AbstractComponents.AbstractComp;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class CartPage extends AbstractComp {

    WebDriver driver;
    public CartPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css=".cartSection h3")
    List<WebElement> cartProductName;

    @FindBy(css="li.totalRow button")
    WebElement checkoutBtn;

    public Boolean verifyProductDisplay(String productName){
        boolean matchfound = cartProductName.stream().anyMatch(cartprod -> cartprod.getText().equalsIgnoreCase("ZARA COAT 3"));
        return matchfound;
    }

    public CheckoutPage goToCheckout(){
        checkoutBtn.click();
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        return checkoutPage;
    }
}
