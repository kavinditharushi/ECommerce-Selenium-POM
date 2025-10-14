package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class CheckoutOverviewPage_updated_01 {

    WebDriver driver;

    public CheckoutOverviewPage_updated_01(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//span[@class='title']")
            public WebElement checkoutOverviewTitle_loc;
    @FindBy(id = "finish")
            public WebElement finishBtn_loc;

    public String verifyOverviewTitle() {
        return checkoutOverviewTitle_loc.getText();
//        Assert.assertTrue(actualTitle.contains(expectedTitle), "Title does not match!");
//        System.out.println("Checkout Overview Page Title: " + actualTitle);

    }


    public LoginPage_Updated_01 finishBtn(){
        finishBtn_loc.click();
        return new LoginPage_Updated_01(driver);
    }


}
