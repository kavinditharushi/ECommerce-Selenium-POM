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

public class TC001_buyProductsFullFlow_updated_01 {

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

        // ----- LOGIN -----
        String productsTitle = new LoginPage_Updated_01(driver)
                .enterUname("standard_user")
                .enterPassword("secret_sauce")
                .loginBtn()
                .handleAlert()
                .ensureProductsTitle();

        Assert.assertTrue(productsTitle.contains("Products"), "Products page not displayed");
        System.out.println("Products page title: " + productsTitle);



        // ----- SELECT PRODUCTS -----
        SelectProducts_updated_01 selectProducts = new SelectProducts_updated_01(driver);
        String firstProductName = new SelectProducts_updated_01(driver)
                .dropDownFilter()
                .scrollDownPage()
                .addToCart()
                .scrollUpPage()
                .getFirstProductName();

        // optional method if you store product name
        System.out.println("Scrolled up to cart icon.");
        System.out.println("the chosen product 1 name = " + firstProductName);


        // ----- CART -----
        CartPage_updated_01 cartPage_updated_01 = selectProducts.redirectToCart();

        //String cartProductName = CartPage_updated_01.getCartProductName();
        String cartProductName = cartPage_updated_01.getCartProductName();
        // Verify product in cart
        System.out.println("Product in cart: " + cartProductName);
        System.out.println("Product in cart: " + cartProductName);
        Assert.assertEquals(cartProductName, firstProductName, "Cart product mismatch with the early selected product");
        // Proceed to checkout
        CheckoutPage_updated_01 checkoutPage_updated_01 = cartPage_updated_01.gotoCheckout();


        // ----- CHECKOUT FORM -----
        checkoutPage_updated_01 = new CheckoutPage_updated_01(driver);
        checkoutPage_updated_01.enterFirstName("User")
                .continueFlow1()
                // Check and print error message
                .printErrorMessage("Error after First Name: ")
                .enterLastName("QA")
                .continueFlow1()
                // Check and print error message
                .printErrorMessage("Error after Last Name: ")
                .enterPostalCode("1234");

        CheckoutOverviewPage_updated_01 checkoutOverviewPage_01 = new CheckoutOverviewPage_updated_01(driver);

// Get the title text
        String overviewTitle = checkoutOverviewPage_01.verifyOverviewTitle();
        Assert.assertTrue(overviewTitle.contains("Checkout: Overview"), "Overview page title mismatch");

// Finish checkout and return to login page
        LoginPage_Updated_01 loginPage_updated_01 = checkoutOverviewPage_01.finishBtn();

        String currentURL = loginPage_updated_01.getCurrentURL();
        Assert.assertTrue(currentURL.contains("saucedemo.com"));
        System.out.println("Checkout completed and returned to login page: " + currentURL);
    }

    @AfterMethod
    public void closeBrowser() {
        //driver.quit();
    }

}
