package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {


    WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    By cartItem1Name_loc = By.xpath("//div[@class='inventory_item_name']");
    By checkoutBut_loc = By.id("checkout");

    public String getCartProductName() {
        return driver.findElement(cartItem1Name_loc).getText();
    }

    public void gotoCheckout(){
        driver.findElement(checkoutBut_loc).click();
    }


}
