package tests;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RefTest {
    public static void main(String[] args) {

        
        WebDriver driver = new FirefoxDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            
            driver.get("https://www.saucedemo.com/");
            driver.manage().window().maximize();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name")))
                    .sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();

            
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("add-to-cart-sauce-labs-backpack")))
                    .click();

            
            driver.findElement(By.className("shopping_cart_link")).click();
            WebElement cartItem = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.className("inventory_item_name"))
            );

            if (cartItem.getText().equals("Sauce Labs Backpack")) {
                System.out.println("Test Passed: Product added to cart.");
            } else {
                System.out.println("Test Failed: Product not found in cart.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
           // driver.quit();
        }
    }
}
