package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutOverviewPage {

    WebDriver driver;

    public CheckoutOverviewPage(WebDriver driver) {
        this.driver = driver;
    }

    By checkoutOverviewTitle_loc = By.xpath("//span[@class='title']");
    By finishBtn_loc = By.id("finish");

    public String checkoutOverviewTitle(){

        String checkoutOverviewTitle = driver.findElement(checkoutOverviewTitle_loc).getText();
        return checkoutOverviewTitle;
    }

    public void finishBtn(){
        driver.findElement(finishBtn_loc).click();
    }


}
