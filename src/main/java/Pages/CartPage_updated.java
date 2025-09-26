package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage_updated {


    WebDriver driver;

    public CartPage_updated(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//div[@class='inventory_item_name']")
            public WebElement cartItem1Name_loc;

    @FindBy(id = "checkout")
            public WebElement checkoutBut_loc;


    public String getCartProductName() {
        cartItem1Name_loc.getText();
        return "";
    }

    public void gotoCheckout(){
        checkoutBut_loc.click();
    }


}
