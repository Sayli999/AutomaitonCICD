package PageObjects;

import AbstractComponents.AbstractComp;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage extends AbstractComp {

    WebDriver driver;
    public CheckoutPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css="[placeholder='Select Country']")
    WebElement country;

    @FindBy(css=".action__submit")
    WebElement placeOrderBtn;

    @FindBy(xpath = "//button[contains(@class,'ta-item')])[2]")
    WebElement selectCountry;

    By results=By.cssSelector(".ta-results");

    public void setCountry(String countryName)
    {
        Actions actions=new Actions(driver);
        actions.sendKeys(country,countryName).build().perform();
        waitForElementToAppear(results);
        selectCountry.click();
    }

    public ConfirmationPage submitOrder()
    {
        placeOrderBtn.click();
        ConfirmationPage confirm = new ConfirmationPage(driver);
        return confirm;

    }




}
