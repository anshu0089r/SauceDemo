package LOGIN_FUNCTIONALITY;

import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class emptyCredentialsLoginTest {

    public static void main(String[] args) throws Exception {

        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream("src/test/resources/locator.properties");
        prop.load(fis);
        fis.close();
        
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");

        WebElement loginButton = driver.findElement(By.xpath(prop.getProperty("loginButton.xpath")));

        loginButton.click();

        WebElement errorMessage = driver.findElement(
            By.xpath(prop.getProperty("error.xpath"))
        );

        String actualMessage = errorMessage.getText();

        if (actualMessage.contains("Username is required")) {
            System.out.println("PASSED: Login prevented for empty credentials.");
        } else {
            System.out.println("FAILED: Expected error message was not displayed.");
        }

    }
}