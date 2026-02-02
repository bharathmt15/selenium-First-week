package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Lovable {

    WebDriver driver;

    @FindBy(xpath = "//a[@href='/auth']")
    WebElement SignBtn;

    @FindBy(id = "email")
    WebElement Email;

    @FindBy(id = "password")
    WebElement pass;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement sign;

    public Lovable(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void Validlogin(String email , String password){
        SignBtn.click();
        Email.sendKeys(email);
        pass.sendKeys(password);
        sign.click();
    }
}
