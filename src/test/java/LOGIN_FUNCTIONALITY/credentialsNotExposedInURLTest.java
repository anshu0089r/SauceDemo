package LOGIN_FUNCTIONALITY;

import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class credentialsNotExposedInURLTest {

    public static void main(String[] args) throws Exception {

        ChromeDriver driver = new ChromeDriver();

        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream("src/test/resources/locator.properties");
        prop.load(fis);
        fis.close();

        driver.get("https://www.saucedemo.com/");

        driver.findElement(By.xpath(prop.getProperty("username.xpath"))).sendKeys("wrong_user");

        driver.findElement(By.xpath(prop.getProperty("password.xpath"))).sendKeys("wrong_password");

        driver.findElement(By.xpath(prop.getProperty("loginButton.xpath"))).click();

        String currentURL = driver.getCurrentUrl();

        if (!currentURL.contains("wrong_user")
                && !currentURL.contains("wrong_password")) {

            System.out.println("Passed: Credentials are not exposed in the URL.");

        } else {

            System.out.println("Failed: Credentials found in the URL.");
        }
    }
}