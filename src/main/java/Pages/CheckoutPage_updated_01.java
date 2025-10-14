package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import Pages.CheckoutPage_updated_01;


public class CheckoutPage_updated_01 {
    WebDriver driver;

    public CheckoutPage_updated_01(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }


    // PageFactory style element identification
    @FindBy(id = "first-name")
    public WebElement firstName_loc;

    @FindBy(id = "last-name")
    public WebElement lastName_loc;

    @FindBy(id = "postal-code")
    public WebElement postalCode_loc;

    @FindBy(id = "continue")
    public WebElement continueBtn_loc;

    @FindBy(xpath = "//div[@class='error-message-container error']")
    public WebElement errorMessage1_loc;



    public CheckoutPage_updated_01 enterFirstName(String firstName){
        firstName_loc.sendKeys(firstName);
        return this;
    }

    public CheckoutPage_updated_01 continueFlow1(){
        continueBtn_loc.click();
        return this;
    }

    public String getErrorMessage() {return errorMessage1_loc.getText();

    }

    public CheckoutPage_updated_01 enterLastName(String lastName) {
        lastName_loc.sendKeys(lastName);
        return this;
    }

    public CheckoutPage_updated_01 printErrorMessage(String step) {
        System.out.println("Error " + step + ": " + getErrorMessage());
        return this; // enable chaining
    }


    public CheckoutOverviewPage_updated_01 enterPostalCode(String postalCode){
        postalCode_loc.sendKeys(postalCode);
        continueBtn_loc.click();
        return new CheckoutOverviewPage_updated_01(driver);
    }




}
