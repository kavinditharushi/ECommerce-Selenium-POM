package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage_updated {
    WebDriver driver;

    public CheckoutPage_updated(WebDriver driver) {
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



    public void enterFirstName(){
        firstName_loc.sendKeys("User");
    }

    public void continueFlow1(){
        continueBtn_loc.click();
    }

    public String getErrorMessage() {errorMessage1_loc.getText();

        return "";
    }

    public void enterLastName(){lastName_loc.sendKeys("QA");
    }

    public void enterPostalCode(){
        postalCode_loc.sendKeys("1234");
    }


}
