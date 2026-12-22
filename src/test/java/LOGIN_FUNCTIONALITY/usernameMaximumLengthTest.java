
package LOGIN_FUNCTIONALITY;

import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class usernameMaximumLengthTest {

    public static void main(String[] args) throws Exception {

        ChromeDriver driver = new ChromeDriver();

        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream("src/test/resources/locator.properties");
        prop.load(fis);
        fis.close();

        driver.get("https://www.saucedemo.com/");

        WebElement username = driver.findElement(By.xpath(prop.getProperty("username.xpath")));

        String longUsername = "abcdefghijklmnopqrstuvwxyz"
                            + "abcdefghijklmnopqrstuvwxyz"
                            + "abcdefghijklmnopqrstuvwxyz";

        username.sendKeys(longUsername);

        String enteredUsername = username.getAttribute("value");

        if (enteredUsername.equals(longUsername)) {
            System.out.println("Passed: Username field accepts long input.");
        } else {
            System.out.println("Failed: Username input was restricted.");
        }
    }
}
