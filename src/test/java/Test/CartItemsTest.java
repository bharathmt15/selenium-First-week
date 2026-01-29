package Test;

import Pages.CartItems;
import Pages.Loginpage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CartItemsTest {
    @Test
    void ValidItemsadd(){
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();
        Loginpage login = new Loginpage(driver);
        login.LoginBtnFunc("standard_user" , "secret_sauce");

        CartItems crt = new CartItems(driver);
        crt.addToCart();
        crt.OpenCart();
        crt.CheckOut("Bharath" , "Kumar" , "500");
        String url = driver.getCurrentUrl();
        System.out.println(url);
        Assertions.assertTrue(url.contains("inventory.html"));
         driver.quit();
    }
}
