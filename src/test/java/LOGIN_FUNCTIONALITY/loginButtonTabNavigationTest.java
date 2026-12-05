package LOGIN_FUNCTIONALITY;

import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class loginButtonTabNavigationTest {

    public static void main(String[] args) throws Exception {

        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream("src/test/resources/locator.properties");
        prop.load(fis);
        fis.close();

        ChromeDriver driver = new ChromeDriver();
        
        driver.get("https://www.saucedemo.com/");

        WebElement username = driver.findElement(By.xpath(prop.getProperty("username.xpath")));

        WebElement password = driver.findElement(By.xpath(prop.getProperty("password.xpath")));

        WebElement loginButton = driver.findElement(By.xpath(prop.getProperty("loginButton.xpath")));

        username.click();
        username.sendKeys(Keys.TAB);
        password.sendKeys(Keys.TAB);

        WebElement activeElement = driver.switchTo().activeElement();

        if (activeElement.equals(loginButton)) {
            System.out.println("PASSED: TAB key moves focus to Login button.");
        } else {
            System.out.println("FAILED: TAB key navigation is incorrect.");
        }

    }
}