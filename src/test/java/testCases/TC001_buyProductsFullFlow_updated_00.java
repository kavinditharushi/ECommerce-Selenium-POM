package testCases;

import Pages.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class TC001_buyProductsFullFlow_updated_00 {

    WebDriver driver;
//    String firstProductName;

    @BeforeMethod
    public void openPage() {

//        ChromeOptions options = new ChromeOptions();
//        driver = new ChromeDriver(options);

        System.setProperty("webdriver.edge.driver", "D:/edgedriver_win32/msedgedriver.exe");
        EdgeOptions options = new EdgeOptions();


        // IMPORTANT: assign to the class-level driver (do NOT redeclare local variable)
        driver = new EdgeDriver(options);


        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(18));  //globle wait-avoid "no such element" errors
        driver.get("https://www.saucedemo.com/");
    }

    @Test
    public void TC_001() {

        userLogin();
        //productName comes from productsAddToCart()
        String firstProductName = productsAddToCart();
        verifyCart(firstProductName);
        userContinueCheckout();
        verifyCheckoutOverview();

    }

    public void userLogin() {
        //call method-class name variable=new constructor()
        LoginPage loginPage_updated_00 = new LoginPage(driver);
        loginPage_updated_00.enterUname("standard_user");
        loginPage_updated_00.enterPassword("secret_sauce");
        loginPage_updated_00.loginBtn();


    }

    public String productsAddToCart() {
        SelectProducts selectProducts_updated_00 = new SelectProducts(driver);
        selectProducts_updated_00.handleAlert();

        String actualText = selectProducts_updated_00.ensureProductsTitle();
        ;
        Assert.assertTrue(actualText.contains("Products"));
        System.out.println("the products page title= " + actualText);

        selectProducts_updated_00.dropDownFilter();

        String firstProductName = selectProducts_updated_00.scrollDownPage();
        System.out.println("the choosed product 1 name= " + firstProductName);

        selectProducts_updated_00.addToCart();

        selectProducts_updated_00.scrollUpPage();

        selectProducts_updated_00.redirectToCart();
        return firstProductName;
    }

    public void verifyCart(String expectedProductName) {
        // Verify product in cart
        CartPage cartPage_updated_00 = new CartPage(driver);
        String cartProductName = cartPage_updated_00.getCartProductName();
        System.out.println("Product in cart: " + cartProductName);


        Assert.assertEquals(cartProductName, expectedProductName, "The chosen product and cart product are not the same");

        cartPage_updated_00.gotoCheckout();
    }

    public void userContinueCheckout() {
        CheckoutPage checkoutPage_Updated_00 = new CheckoutPage(driver);
        checkoutPage_Updated_00.enterFirstName();
        checkoutPage_Updated_00.continueFlow1();
        // Check and print error message
        System.out.println("Error after First Name: " + checkoutPage_Updated_00.getErrorMessage());

        checkoutPage_Updated_00.enterLastName();
        checkoutPage_Updated_00.continueFlow1();
        // Check and print error message
        System.out.println("Error after Last Name: " + checkoutPage_Updated_00.getErrorMessage());

        checkoutPage_Updated_00.enterPostalCode();
        checkoutPage_Updated_00.continueFlow1();
    }

    public void verifyCheckoutOverview() {
        CheckoutOverviewPage checkoutOverviewPage_updated_00 = new CheckoutOverviewPage(driver);
        checkoutOverviewPage_updated_00.checkoutOverviewTitle();
        String actualText1 = checkoutOverviewPage_updated_00.checkoutOverviewTitle();
        ;
        Assert.assertTrue(actualText1.contains("Checkout: Overview"));
        System.out.println("the Checkout: Overview page title= " + actualText1);
        checkoutOverviewPage_updated_00.finishBtn();

        // Verify URL contains "saucedemo.com" (or exact login page URL)
        String currentURL = driver.getCurrentUrl();
        Assert.assertTrue(currentURL.contains("saucedemo.com"), "Not redirected to login page after finishing checkout!");
        System.out.println("Redirected URL: " + currentURL);
    }

    @AfterMethod
    public void closeBrowser() {
        //driver.quit();
    }

}
