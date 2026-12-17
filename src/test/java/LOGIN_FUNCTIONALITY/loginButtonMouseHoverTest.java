
package LOGIN_FUNCTIONALITY;

import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class loginButtonMouseHoverTest {

    public static void main(String[] args) throws Exception {

        ChromeDriver driver = new ChromeDriver();

        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream("src/test/resources/locator.properties");
        prop.load(fis);
        fis.close();
        
        driver.get("https://www.saucedemo.com/");

        driver.findElement(By.xpath(prop.getProperty("username.xpath"))).sendKeys("standard_user");

        driver.findElement(By.xpath(prop.getProperty("password.xpath"))).sendKeys("secret_sauce");

        WebElement loginButton = driver.findElement(By.xpath(prop.getProperty("loginButton.xpath")));

        // Create Actions object
        Actions action = new Actions(driver);

        // Move mouse pointer over Login button
        action.moveToElement(loginButton).perform();

        // Click Login button
        loginButton.click();

        String currentURL = driver.getCurrentUrl();

        if (currentURL.contains("inventory.html")) {
            System.out.println("Passed: Login successful after mouse hover.");
        } else {
            System.out.println("Failed");
        }
    }
}
