package Pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SelectProducts {


    private final WebDriverWait wait;
    WebDriver driver;

    public SelectProducts(WebDriver driver) {
        this.driver = driver;
        // initialize wait with 10 seconds
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    By productsTitle_loc = By.xpath("//*[text()='Products']");
    By productsDropDown_loc = By.xpath("//select[@class='product_sort_container']");
    By product1_loc = By.xpath("//div[normalize-space()='Sauce Labs Backpack']");
    By pageFooter_loc = By.className("footer");
    By addToCartBTN1_loc = By.id("add-to-cart-sauce-labs-backpack");
    By cart_loc = By.className("shopping_cart_link");
    By cartItem1Name_loc = By.xpath("//div[@class='inventory_item_name']");


    public SelectProducts handleAlert() {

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

    public String ensureProductsTitle() {

        String productsText = driver.findElement(productsTitle_loc).getText();
        return productsText;
    }

    public SelectProducts dropDownFilter() {
        WebElement productsSortingDropDown_ele = driver.findElement(productsDropDown_loc);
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

        return this;
    }

    public String scrollDownPage() {
        WebElement element = driver.findElement(product1_loc);
        String product1Name = element.getText();
        Actions actions = new Actions(driver);
        WebElement footer = driver.findElement(pageFooter_loc);
        actions.moveToElement(footer).perform();

        return product1Name;
    }

    public SelectProducts addToCart() {

        //WebElement addToCartBtn1 = wait.until(ExpectedConditions.elementToBeClickable(addToCartBTN1_loc));   //  HIGHLIGHT
        //addToCartBtn1.click();
        driver.findElement(addToCartBTN1_loc).click();
        System.out.println("clicked add to cart btn");
        return this;

    }

    public void scrollUpPage() {

        Actions actions = new Actions(driver);
        WebElement cart = driver.findElement(cart_loc);
        actions.moveToElement(cart).perform();

    }

    public void redirectToCart() {
        driver.findElement(cart_loc).click();
    }

}
