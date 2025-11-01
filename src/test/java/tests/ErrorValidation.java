package tests;

import PageObjects.CartPage;
import PageObjects.CheckoutPage;
import PageObjects.ConfirmationPage;
import PageObjects.ProductCatalog;
import TestComp.BaseTest;
import TestComp.Retry;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.List;

public class ErrorValidation extends BaseTest {
   String productName = "ZARA COAT 3";
    @Test(retryAnalyzer = Retry.class)
    public void errorOrder() throws IOException {
//        String usermail = "sk99@gmail.com";
//        String password = "Ssk@123";

        ProductCatalog pc = lp.loginApplication("sk99@gmail.com", "Ssk@123");
        Assert.assertEquals(lp.getErrorMessage(), "Incorrect email or password.");

    }

    @Test
    public void ProductValidation() throws IOException {
        String usermail = "sk99@gmail.com";
        String password = "Ssk@1234";

        ProductCatalog pc = lp.loginApplication(usermail, password);

        List<WebElement> products = pc.getProductList();
        pc.addProductToCart(productName);

        CartPage cp = pc.gotoCartPage();
        boolean match = cp.verifyProductDisplay(productName);
        Assert.assertTrue(match);
}
}
