package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage_updated_01 {


    WebDriver driver;

    public CartPage_updated_01(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//div[@class='inventory_item_name']")
            public WebElement cartItem1Name_loc;

    @FindBy(id = "checkout")
            public WebElement checkoutBut_loc;


    public String getCartProductName() {
        return cartItem1Name_loc.getText();

    }

    public CheckoutPage_updated_01 gotoCheckout(){
        checkoutBut_loc.click();
        return new CheckoutPage_updated_01(driver);
    }


}
