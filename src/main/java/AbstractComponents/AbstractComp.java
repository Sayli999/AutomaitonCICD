package AbstractComponents;


import PageObjects.CartPage;
import PageObjects.OrdersPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

//sharing common code, we use this class
public class AbstractComp {

    WebDriver driver;

    public AbstractComp(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "[routerlink*='cart']")
    WebElement cartHeader;

    @FindBy(css="[routerlink*='myorders']")
    WebElement ordersHeader;


        public void waitForElementToAppear(By findBy ){
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
        }

    public CartPage gotoCartPage(){
        //waitForElementToAppear(cartheader);
        cartHeader.click();
        CartPage cp= new CartPage(driver);
        return cp;

        //return new CartPage(driver);
    }
    public OrdersPage gotoOrdersPage(){
        //waitForElementToAppear(cartheader);
        ordersHeader.click();
        OrdersPage op= new OrdersPage(driver);
        return op;

        //return new CartPage(driver);

    }

        public void waitForElementToDisappear(WebElement element){
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.invisibilityOf(element));
        }



    }

