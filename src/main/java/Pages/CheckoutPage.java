package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {
    WebDriver driver;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    By firstName_loc = By.id("first-name");
    By lastName_loc = By.id("last-name");
    By postalCode_loc = By.id("postal-code");
    By continueBtn_loc = By.id("continue");
    By errorMessage1_loc =By.xpath("//div[@class='error-message-container error']");


    public void enterFirstName(){
        driver.findElement(firstName_loc).sendKeys("User");
    }

    public void continueFlow1(){
        driver.findElement(continueBtn_loc).click();
    }

    public String getErrorMessage() {
        return driver.findElement(errorMessage1_loc).getText();
    }


    public void enterLastName(){
        driver.findElement(lastName_loc).sendKeys("QA");
    }

    public void enterPostalCode(){
        driver.findElement(postalCode_loc).sendKeys("1234");
    }


}
