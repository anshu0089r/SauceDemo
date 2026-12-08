
package LOGIN_FUNCTIONALITY;

import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.Keys;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class reenterCredentialsLoginTest {

    public static void main(String[] args) throws Exception {

        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream("src/test/resources/locator.properties");
        prop.load(fis);
        fis.close();

        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com/");

        WebElement username = driver.findElement(By.xpath(prop.getProperty("username.xpath")));

        WebElement password = driver.findElement(By.xpath(prop.getProperty("password.xpath")));

        WebElement loginButton = driver.findElement(By.xpath(prop.getProperty("loginButton.xpath")));

        username.sendKeys("invalid_user");
        password.sendKeys("wrong_password");

        username.click();
        username.sendKeys(Keys.CONTROL + "a");
        username.sendKeys(Keys.BACK_SPACE);

        password.click();
        password.sendKeys(Keys.CONTROL + "a");
        password.sendKeys(Keys.BACK_SPACE);
        
        username.sendKeys("standard_user");
        password.sendKeys("secret_sauce");

        
        loginButton.click();

        String actualURL = driver.getCurrentUrl();

        if (actualURL.contains("inventory.html")) {
            System.out.println("PASSED: Login successful after clearing and re-entering credentials.");
        } else {
            System.out.println("FAILED: Login unsuccessful.");
        }
    }
}
