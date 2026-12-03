package LOGIN_FUNCTIONALITY;

import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class passwordFieldClearTest {

    public static void main(String[] args) throws Exception {

        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream("src/test/resources/locator.properties");
        prop.load(fis);
        fis.close();

        ChromeDriver driver = new ChromeDriver();

        driver.get("https://www.saucedemo.com/");

        WebElement password = driver.findElement(By.xpath(prop.getProperty("password.xpath")));
        password.sendKeys("secret_sauce");

        password.clear();
        String text = password.getAttribute("value");

        if (text.isEmpty()) {
            System.out.println("PASSED: Password field is cleared successfully.");
        } else {
            System.out.println("FAILED: Password field is not cleared.");
        }

    }
}