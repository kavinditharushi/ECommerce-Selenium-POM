package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class LoginPage_Updated {

    //bcz we use this driver globally
    WebDriver driver;

    public LoginPage_Updated(WebDriver driver) {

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




    public void enterUname(){

        userName_loc.sendKeys();
    }

    public void enterPassword(){

        pw_loc.sendKeys();
    }

    public void loginBtn() {

        loginBtn_loc.click();
    }



}
