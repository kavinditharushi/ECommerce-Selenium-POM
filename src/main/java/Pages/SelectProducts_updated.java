package Pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SelectProducts_updated {


    private final WebDriverWait wait;
    WebDriver driver;

    public SelectProducts_updated(WebDriver driver) {
        this.driver = driver;
        // initialize wait with 10 seconds
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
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



    public void handleAlert() {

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
    }

    public String ensureProductsTitle() {

        String productsText = productsTitle_loc.getText();
        return productsText;
    }

    public void dropDownFilter() {
        WebElement productsSortingDropDown_ele = productsDropDown_loc;
        Select dropDown1 = new Select(productsSortingDropDown_ele);
        dropDown1.selectByVisibleText("Price (low to high)");


        // Fixed 5-second pause to see the change
        try {
            Thread.sleep(5000); // 5 seconds
        } catch (InterruptedException e) {
            //print the call stack at the point where the exception occurred,-print stack trace
            e.printStackTrace();
        }

        //Wait until first product is visible after sort
       //WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
       //wait.until(ExpectedConditions.visibilityOfElementLocated(product1_loc));


    }

    public String scrollDownPage() {
        WebElement element = product1_loc;
        String product1Name = element.getText();
        Actions actions = new Actions(driver);
        WebElement footer = pageFooter_loc;
        actions.moveToElement(footer).perform();

        return product1Name;
    }

    public void addToCart() {

        //WebElement addToCartBtn1 = wait.until(ExpectedConditions.elementToBeClickable(addToCartBTN1_loc));   //  HIGHLIGHT
        //addToCartBtn1.click();
        addToCartBTN1_loc.click();
        System.out.println("clicked add to cart btn");

    }

    public void scrollUpPage() {

        Actions actions = new Actions(driver);
        WebElement cart = cart_loc;
        actions.moveToElement(cart).perform();

    }

    public void redirectToCart() {
        cart_loc.click();
    }

}
