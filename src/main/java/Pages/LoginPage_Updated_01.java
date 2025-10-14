package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class LoginPage_Updated_01 {

    //bcz we use this driver globally
    WebDriver driver;

    public LoginPage_Updated_01(WebDriver driver) {

        //stores the WebDriver-not for identify the elements but for actions (alerts, waits, window handling, actions, etc.)
        this.driver = driver;

        //element identification - "This" - we need to catch the elements but what is the clz?- answer -this clz
        //initializes all @FindBy WebElements inside this class.
        PageFactory.initElements(driver, this);
    }

    //first approach

    //element identification
    //@FindBy(how= How.ID,using ="user-name")
    //public WebElement userName_loc;

    //second Approach
    @FindBy(id = "user-name")
    public WebElement userName_loc;

    @FindBy(id = "password")
    public WebElement pw_loc;

    @FindBy(id = "login-button")
    public WebElement loginBtn_loc;




    public LoginPage_Updated_01 enterUname(String uName){

        userName_loc.sendKeys(uName);
        return this;
    }

    public LoginPage_Updated_01 enterPassword(String pword){

        pw_loc.sendKeys(pword);
        return this;
    }

    public SelectProducts loginBtn() {

        loginBtn_loc.click();
        return new SelectProducts(driver);
    }

    public String getCurrentURL() {
        return driver.getCurrentUrl();
    }


}
