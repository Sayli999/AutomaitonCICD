package PageObjects;

import AbstractComponents.AbstractComp;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends AbstractComp {

    WebDriver driver;

    public LoginPage(WebDriver driver) {
        super(driver);// A constructor is a special method that initializes objects of a class
        this.driver = driver; // Initialize the WebDriver instance
        PageFactory.initElements(driver, this); // Initialize WebElements using PageFactory,so that @FindBy annotations are processed
    }
   // WebElement userName=driver.findElement(By.id("userEmail"));
   // WebElement password=driver.findElement(By.id("userPassword"));


    @FindBy(id="userEmail")
    WebElement userEmail;

    @FindBy(id="userPassword")
    WebElement userPassword;

    @FindBy(id="login")
    WebElement loginButton;

    @FindBy(css="[class*='flyInOut']")
    WebElement errorMessage;

   public ProductCatalog loginApplication(String email, String password){
        userEmail.sendKeys(email);
        userPassword.sendKeys(password);
        loginButton.click();
       ProductCatalog pc = new ProductCatalog(driver);
       return pc;
}

public String getErrorMessage(){
     return errorMessage.getText();
}

public void goTo() {
     driver.get("https://rahulshettyacademy.com/client");
}

}
