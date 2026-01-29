import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {

    @Test
    void validTestLogin() {
        WebDriver driver = new ChromeDriver();

        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        String url = driver.getCurrentUrl();
        System.out.print(url);
        driver.quit();
    }

    @Test
    void InvalidLogin(){
        WebDriver driver = new ChromeDriver();

        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();
        // user_name and password both are wrong
        driver.findElement(By.xpath("//input[@name='user-name']")).sendKeys("users");
        driver.findElement(By.id("password")).sendKeys("secret_sauces");
        driver.findElement(By.id("login-button")).click();
        String er = driver.findElement(By.xpath("//h3[@data-test='error']")).getText();
        System.out.print(er);
        Assertions.assertEquals("Epic sadface: Username and password do not match any user in this service", er);
        String url = driver.getCurrentUrl();
        System.out.print(url);
        driver.quit();
    }
}
