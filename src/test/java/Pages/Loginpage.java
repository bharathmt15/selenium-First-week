package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Loginpage {
    //username password login button

    WebDriver driver;
    private By username = By.id("user-name");
    private By password = By.id("password");
    private By loginbtn = By.id("login-button");

    public Loginpage(WebDriver driver){
        this.driver = driver;
    }

    public void LoginBtnFunc(String user , String passkey){
        driver.findElement(username).sendKeys(user);
        driver.findElement(password).sendKeys(passkey);
        driver.findElement(loginbtn).click();
    }
}
