package PageObjects;

import AbstractComponents.AbstractComp;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ProductCatalog extends AbstractComp {

    WebDriver driver;

    public ProductCatalog(WebDriver driver) {
        super(driver);// A constructor is a special method that initializes objects of a class
        this.driver = driver; // Initialize the WebDriver instance
        PageFactory.initElements(driver, this); // Initialize WebElements using PageFactory,so that @FindBy annotations are processed
    }
    //List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));

    @FindBy(css = ".mb-3")
    List<WebElement> products;
    By productsBy=By.cssSelector(".mb-3");
    By addToCart=By.cssSelector(".card-body button:last-of-type");
    By toastMessage=By.cssSelector("#toast-container");

    @FindBy(css=".ng-animating")
    WebElement ngAnimate;


    public  List<WebElement> getProductList(){
        waitForElementToAppear(productsBy);
        return products;
    }

    public WebElement getProductName(String prodName){
        WebElement prod=getProductList().stream().filter(product->product.findElement(By.cssSelector("b")).getText().equals(prodName)).findFirst().orElse(null);
        return prod;
    }
    public void addProductToCart(String prodName){
        WebElement prod=getProductName(prodName);
        prod.findElement(addToCart).click();
        waitForElementToAppear(toastMessage);
        waitForElementToDisappear(ngAnimate);
    }

}
