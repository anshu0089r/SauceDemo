
package LOGIN_FUNCTIONALITY;

import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class credentialsAfterRefreshTest {

    public static void main(String[] args) throws Exception {

        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream("src/test/resources/locator.properties");
        prop.load(fis);
        fis.close();

        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com/");

        WebElement username = driver.findElement(
            By.xpath(prop.getProperty("username.xpath"))
        );

        WebElement password = driver.findElement(
            By.xpath(prop.getProperty("password.xpath"))
        );

        username.sendKeys("standard_user");
        password.sendKeys("secret_sauce");

        driver.navigate().refresh();

        username = driver.findElement(By.xpath(prop.getProperty("username.xpath")));

        password = driver.findElement(By.xpath(prop.getProperty("password.xpath")));

        String usernameValue = username.getAttribute("value");
        String passwordValue = password.getAttribute("value");

        if (usernameValue.isEmpty() && passwordValue.isEmpty()) {
            System.out.println("PASSED: Credentials cleared after refresh.");
        } else {
            System.out.println("FAILED: Credentials were retained after refresh.");
        }
    }
}
