package SauseLabs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class SauceDemoCartTest {
    public static void main(String[] args) {
        System.setProperty("webdriver.gecko.driver", "./softwares/geckodriver.exe");
        WebDriver driver = new FirefoxDriver();
        driver.get("https://www.saucedemo.com/v1/");
        driver.manage().window().maximize();
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        WebElement addToCartBtn = driver.findElement(By.xpath("//div[text()='Sauce Labs Backpack']/ancestor::div[@class='inventory_item']//button"));
        addToCartBtn.click();
        String cartCount = driver.findElement(By.className("shopping_cart_badge")).getText();
            if (cartCount.equals("1")) {
                System.out.println("Test Passed: Cart count updated to 1");
            } else {
                System.out.println("Test Failed: Expected cart count = 1 but got " + cartCount);
            }
            driver.quit();
    }
}
