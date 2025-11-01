package tests;

import PageObjects.*;
import TestComp.BaseTest;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

public class SubmitOrderTest extends BaseTest {
    String productName = "ZARA COAT 3";

    @Test(dataProvider = "getData")
    public void submitOrder(HashMap<String, String> input) throws IOException {
//          String usermail = "sk99@gmail.com";
//          String password = "Ssk@1234";


        ProductCatalog pc = lp.loginApplication(input.get("email"), input.get("password"));

        List<WebElement> products = pc.getProductList();
        pc.addProductToCart(productName);

        CartPage cp = pc.gotoCartPage();
        boolean match = cp.verifyProductDisplay(productName);
        Assert.assertTrue(match);

        CheckoutPage checkoutPage = cp.goToCheckout();
        checkoutPage.setCountry("india");

        ConfirmationPage confirm = checkoutPage.submitOrder();
        String confirmMessage = confirm.getConfirmationMessage();
        Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));

    }

    @Test(dependsOnMethods = {"submitOrder"})
    public void orderHistoryTest() throws IOException {
        String usermail = "sk99@gmail.com";
        String password = "Ssk@1234";
        ProductCatalog pc = lp.loginApplication(usermail, password);
        OrdersPage op = pc.gotoOrdersPage();
        op.verifyOrderDisplay(productName);


    }

    @DataProvider
    public Object[][] getData() throws IOException {


//         HashMap<String, String> map= new HashMap<String, String>();
//         map.put("email","sk99@gmail.com");
//         map.put("password","Ssk@1234");
//         map.put("product","ZARA-COAT-3");
//
//
//          HashMap<String, String> map1= new HashMap<String, String>();
//          map1.put("email","Saylikonde@gmail.com");
//          map1.put("password","Ssk@1234");
//          map1.put("product","ADIDAS ORIGINAL");

         List<HashMap<String, String>> data= getJsonDataToMap(System.getProperty("user.dir") + "//src//test//java//Data//PurchaseOrder.json");
         return new Object[][]{{data.get(0)}, {data.get(1)}};

    }


}