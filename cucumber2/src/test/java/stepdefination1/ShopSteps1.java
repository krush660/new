package stepdefination1;

import base.DriverFactory;
import io.cucumber.java.en.*;
import pagees1.ShopPage1;
import utils.ConfigReader;
import utils.ScreenshotUtil;

public class ShopSteps1 {

    ShopPage1 shop;

    @Given("user is on login page")
    public void openLoginPage() {
        DriverFactory.initDriver();
        shop = new ShopPage1(DriverFactory.getDriver());
    }

    @When("user logs in with valid credentials")
    public void user_logs_in() {
        shop.login(
            ConfigReader.getProperty("username"),
            ConfigReader.getProperty("password")
        );

        ScreenshotUtil.capture(DriverFactory.getDriver(), "AfterLogin");
    }

    @Then("user adds product to cart")
    public void add_product() {
        shop.addProductToCart();
        shop.openCart();

        ScreenshotUtil.capture(DriverFactory.getDriver(), "AfterAddingProduct");
    }
}
