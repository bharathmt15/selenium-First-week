package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CartItems {
    WebDriver driver;

    private By product = By.id("add-to-cart-sauce-labs-backpack");
    private By cart = By.className("shopping_cart_link");
    private By fname = By.id("first-name");
    private By lname = By.id("last-name");
    private By Postcode = By.id("postal-code");
    private By Chkout = By.id("checkout");
    private By cntBtn = By.id("continue");
    private By fnsh = By.id("finish");
    private By hom = By.id("back-to-products");

    public CartItems(WebDriver driver){
        this.driver = driver;
    }
    public void addToCart(){
        driver.findElement(product).click();
    }
    public void OpenCart(){
        driver.findElement(cart).click();
    }
    public void CheckOut(String firstname ,  String lastname , String Pcode){
        driver.findElement(Chkout).click();
        driver.findElement(fname).sendKeys(firstname);
        driver.findElement(lname).sendKeys(lastname);
        driver.findElement(Postcode).sendKeys(Pcode);
        driver.findElement(cntBtn).click();
        driver.findElement(fnsh).click();
        driver.findElement(hom).click();
    }
}
