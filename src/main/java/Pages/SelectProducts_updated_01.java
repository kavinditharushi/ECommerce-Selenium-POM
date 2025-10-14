package Pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SelectProducts_updated_01 {


    private final WebDriverWait wait;
    WebDriver driver;

    public SelectProducts_updated_01(WebDriver driver) {
        this.driver = driver;
        // initialize wait with 10 seconds
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        PageFactory.initElements(driver, this);
    }


    @FindBy(xpath = "//*[text()='Products']")
    public WebElement productsTitle_loc;

    @FindBy(xpath = "//select[@class='product_sort_container']")
    public WebElement productsDropDown_loc;

    @FindBy(xpath = "//div[normalize-space()='Sauce Labs Backpack']")
    public WebElement product1_loc;

    @FindBy(className = "footer")
    public WebElement pageFooter_loc;

    @FindBy(id = "add-to-cart-sauce-labs-backpack")
    public WebElement addToCartBTN1_loc;

    @FindBy(className = "shopping_cart_link")
    public WebElement cart_loc;

    @FindBy(xpath = "//div[@class='inventory_item_name']")
    public WebElement cartItem1Name_loc;



    public SelectProducts_updated_01 handleAlert() {

        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("Alert text: " + alert.getText());
            alert.accept(); // click OK
        } catch (Exception e) {
            System.out.println("No alert appeared.");
        }

//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
//        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
//        alert.accept();

        return this;
    }

    public String ensureProductsTitle(String pageTitle) {

        return productsTitle_loc.getText();

    }

    public SelectProducts_updated_01 dropDownFilter() {
        Select dropDown1 = new Select(productsDropDown_loc);
        dropDown1.selectByVisibleText("Price (low to high)");


        // Fixed 5-second pause to see the change
        try {
            Thread.sleep(5000); // 5 seconds
        } catch (InterruptedException e) {
            //print the call stack at the point where the exception occurred,-print stack trace
            e.printStackTrace();
        }

        return this;

    }

    public SelectProducts_updated_01 scrollDownPage() {

        new Actions(driver).moveToElement(pageFooter_loc).perform();

        return this;
    }

    public SelectProducts_updated_01 addToCart() {

        addToCartBTN1_loc.click();
        return this;

    }

    public SelectProducts_updated_01 scrollUpPage() {

        new Actions(driver).moveToElement(cart_loc).perform();
        return this;

    }

    public String getFirstProductName() {
        return product1_loc.getText();

    }

    public CartPage_updated_01 redirectToCart() {
        cart_loc.click();
        return new CartPage_updated_01(driver);
    }



}
