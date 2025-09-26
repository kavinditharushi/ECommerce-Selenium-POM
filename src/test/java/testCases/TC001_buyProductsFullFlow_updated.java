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

public class TC001_buyProductsFullFlow_updated {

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
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUname("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.loginBtn();


    }

    public String productsAddToCart() {
        SelectProducts selectProducts = new SelectProducts(driver);
        selectProducts.handleAlert();

        String actualText = selectProducts.ensureProductsTitle();
        ;
        Assert.assertTrue(actualText.contains("Products"));
        System.out.println("the products page title= " + actualText);

        selectProducts.dropDownFilter();

        String firstProductName = selectProducts.scrollDownPage();
        System.out.println("the choosed product 1 name= " + firstProductName);

        selectProducts.addToCart();

        selectProducts.scrollUpPage();

        selectProducts.redirectToCart();
        return firstProductName;
    }

    public void verifyCart(String expectedProductName) {
        // Verify product in cart
        CartPage cartPage = new CartPage(driver);
        String cartProductName = cartPage.getCartProductName();
        System.out.println("Product in cart: " + cartProductName);


        Assert.assertEquals(cartProductName, expectedProductName, "The chosen product and cart product are the same");

        cartPage.gotoCheckout();
    }

    public void userContinueCheckout() {
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.enterFirstName();
        checkoutPage.continueFlow1();
        // Check and print error message
        System.out.println("Error after First Name: " + checkoutPage.getErrorMessage());

        checkoutPage.enterLastName();
        checkoutPage.continueFlow1();
        // Check and print error message
        System.out.println("Error after Last Name: " + checkoutPage.getErrorMessage());

        checkoutPage.enterPostalCode();
        checkoutPage.continueFlow1();
    }

    public void verifyCheckoutOverview() {
        CheckoutOverviewPage checkoutOverviewPage = new CheckoutOverviewPage(driver);
        checkoutOverviewPage.checkoutOverviewTitle();
        String actualText1 = checkoutOverviewPage.checkoutOverviewTitle();
        ;
        Assert.assertTrue(actualText1.contains("Checkout: Overview"));
        System.out.println("the Checkout: Overview page title= " + actualText1);
        checkoutOverviewPage.finishBtn();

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
