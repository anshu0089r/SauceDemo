package LOGIN_FUNCTIONALITY;

import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class usernameTextInputTest {

    public static void main(String[] args) throws Exception {

        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream("src/test/resources/locator.properties");
        prop.load(fis);
        fis.close();

        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com/");

        WebElement username = driver.findElement(By.xpath(prop.getProperty("username.xpath")));

        username.sendKeys("standard_user");

        String enteredText = username.getAttribute("value");

        if (enteredText.equals("standard_user")) 
        {
            System.out.println("PASSED: Username field accepts text input.");
        } 
        else 
        {
            System.out.println("FAILED: Username text was not entered correctly.");
        }
    }
}