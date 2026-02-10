package pagees1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ShopPage1 {

    WebDriver driver;

    By username = By.id("user-name");
    By password = By.id("password");
    By loginBtn = By.id("login-button");
    By addToCart = By.id("add-to-cart-sauce-labs-backpack");
    By cartIcon = By.id("shopping_cart_container");

    public ShopPage1(WebDriver driver) {
        this.driver = driver;
    }

    public void login(String user, String pass) {
        driver.findElement(username).sendKeys(user);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(loginBtn).click();
    }

    public void addProductToCart() {
        driver.findElement(addToCart).click();
    }

    public void openCart() {
        driver.findElement(cartIcon).click();
    }
}
