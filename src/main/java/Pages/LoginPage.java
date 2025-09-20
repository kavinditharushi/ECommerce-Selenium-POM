package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    //bcz we use this driver globally
    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    By userName_loc = By.id("user-name");
    By pw_loc = By.id("password");
    By loginBtn_loc = By.id("login-button");


    public void enterUname(String userName){

        driver.findElement(userName_loc).sendKeys(userName);
    }

    public void enterPassword(String password){

        driver.findElement(pw_loc).sendKeys(password);
    }

    public void loginBtn() {
        driver.findElement(loginBtn_loc).click();
    }



}
