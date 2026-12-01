
package LOGIN_FUNCTIONALITY;

import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class loginFieldsEditableTest {

    public static void main(String[] args) throws Exception {


        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream("src/test/resources/locator.properties");
        prop.load(fis);
        fis.close();

        // Open SauceDemo
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");

        // Locate username field
        WebElement username = driver.findElement(By.xpath(prop.getProperty("username.xpath")));

        // Locate password field
        WebElement password = driver.findElement(By.xpath(prop.getProperty("password.xpath")));

        // Check username field
        boolean usernameEditable = username.isEnabled();

        // Check password field
        boolean passwordEditable = password.isEnabled();

        if (usernameEditable && passwordEditable) {
            System.out.println("PASSED");
            System.out.println("Username field is editable");
            System.out.println("Password field is editable");
        } else {
            System.out.println("FAILED");
        }

    }
}
