package Test;

import Pages.Loginpage;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginpageTest {

    @Test
    void validLogTest(){
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();
        Loginpage login = new Loginpage(driver);
        login.LoginBtnFunc("standard_user" , "secret_sauce");
        driver.quit();
    }
//    @Test
//    void invalid(){
//        WebDriver driver = new ChromeDriver();
//        driver.get("https://www.saucedemo.com/");
//        driver.manage().window().maximize();
//        Loginpage login = new Loginpage(driver);
//        login.LoginBtnFunc("standard_userss" , "secret_sauce");
//        driver.quit();
//    }
}
