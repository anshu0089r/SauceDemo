
package LOGIN_FUNCTIONALITY;

import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class browserForwardAfterBackTest {

    public static void main(String[] args) throws Exception {


        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream(
        		"src/test/resources/locator.properties"
        		);
        prop.load(fis);
        fis.close();
        
        
        ChromeDriver driver = new ChromeDriver();

        // Open SauceDemo
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.xpath(prop.getProperty("username.xpath"))).sendKeys("standard_user");
        driver.findElement(By.xpath(prop.getProperty("password.xpath"))).sendKeys("secret_sauce");

        // Click Login
        driver.findElement(By.xpath(prop.getProperty("loginButton.xpath"))).click();

        // Verify Products page
        String title = driver.findElement(
            By.xpath("//span[@class='title']")
        ).getText();

        if (title.equals("Products")) {
            // Navigate backward
            driver.navigate().back();
            // Navigate forward
            driver.navigate().forward();

            // Verify Products page again
            String forwardTitle = driver.findElement(By.xpath("//span[@class='title']")).getText();

            if (forwardTitle.equals("Products")) {
                System.out.println("PASSED");
                System.out.println("Browser forward navigated to Products page");

            } else {
                System.out.println("FAILED");
            }

        } else {
            System.out.println("FAILED");
            System.out.println("Login unsuccessful");
        }

    }
}
