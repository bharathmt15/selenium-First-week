package Test;

import Pages.Lovable;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LovableTest {

    WebDriver driver;

    @Test
    void ValidloginTest(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://satyamart.lovable.app/");

        Lovable loginPage = new Lovable(driver);
        loginPage.Validlogin("kumarbharat99928@gmail.com", "123456");

        System.out.println(driver.getCurrentUrl());
        driver.quit();
    }
}
