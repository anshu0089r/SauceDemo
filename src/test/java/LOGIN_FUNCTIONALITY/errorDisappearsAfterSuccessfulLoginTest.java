package LOGIN_FUNCTIONALITY;

import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Keys;

public class errorDisappearsAfterSuccessfulLoginTest {

    public static void main(String[] args) throws Exception {

    	ChromeDriver driver = new ChromeDriver();

        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream("src/test/resources/locator.properties");
        prop.load(fis);
        fis.close();

        driver.get("https://www.saucedemo.com/");

        // Enter invalid credentials
        driver.findElement(By.xpath(prop.getProperty("username.xpath"))).sendKeys("wrong_user");

        driver.findElement(By.xpath(prop.getProperty("password.xpath"))).sendKeys("wrong_password");

        driver.findElement(By.xpath(prop.getProperty("loginButton.xpath"))).click();

        // Clear fields and enter valid credentials
        driver.findElement(By.xpath(prop.getProperty("username.xpath"))).sendKeys(Keys.CONTROL + "a", Keys.BACK_SPACE);

        driver.findElement(By.xpath(prop.getProperty("password.xpath"))).sendKeys(Keys.CONTROL + "a", Keys.BACK_SPACE);

        driver.findElement(By.xpath(prop.getProperty("username.xpath"))).sendKeys("standard_user");

        driver.findElement(By.xpath(prop.getProperty("password.xpath"))).sendKeys("secret_sauce");

        driver.findElement(By.xpath(prop.getProperty("loginButton.xpath"))).click();

        boolean errorPresent = driver.findElements(By.xpath(prop.getProperty("error.xpath"))).size() > 0;

        if (!errorPresent && driver.getCurrentUrl().contains("inventory.html")) {
            System.out.println("Passed: Error message disappears after successful login.");
        } else {
            System.out.println("Failed");
        }
    }
}