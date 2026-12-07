package com.browserstack.sts.steps;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import com.browserstack.sts.support.DriverHooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AppSteps {
    private WebDriver d() {
        return DriverHooks.driver();
    }

    private WebDriverWait waitFor() {
        return new WebDriverWait(d(), Duration.ofSeconds(10));
    }

    @Given("I open the page {string}")
    public void openPage(String path) {
        d().get(DriverHooks.baseUrl() + path);
    }

    @Given("I open the home page")
    public void openHome() {
        openPage("/");
    }

    @Given("I open the login page")
    public void openLogin() {
        openPage("/login");
    }

    @Given("I open the products page")
    public void openProducts() {
        openPage("/products");
    }

    @When("I log in with {string} and {string}")
    public void login(String email, String password) {
        d().findElement(By.id("email-input")).sendKeys(email);
        d().findElement(By.id("password-input")).sendKeys(password);
        d().findElement(By.id("login-submit")).click();
    }

    @When("I toggle password visibility")
    public void togglePassword() {
        d().findElement(By.cssSelector("[aria-label*='password' i]")).click();
    }

    @When("I add product {string} to the cart")
    public void addProduct(String id) {
        waitFor().until(ExpectedConditions.elementToBeClickable(By.id("add-to-cart-" + id))).click();
    }

    @Then("I see the login error banner")
    public void loginError() {
        String text = waitFor().until(ExpectedConditions.visibilityOfElementLocated(By.id("login-error"))).getText();
        assertTrue(text.contains("Login failed"));
    }

    @Then("the password field type is {string}")
    public void passwordType(String type) {
        assertEquals(type, d().findElement(By.id("password-input")).getAttribute("type"));
    }

    @Then("the cart badge count is {int}")
    public void cartBadge(int count) {
        var badges = d().findElements(By.id("cart-badge"));
        int actual = badges.isEmpty() ? 0 : Integer.parseInt(badges.get(0).getText().trim());
        assertEquals(count, actual);
    }

    @Then("at least {int} product card is shown")
    public void productCards(int min) {
        waitFor().until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("[id^='product-card']")));
        assertTrue(d().findElements(By.cssSelector("[id^='product-card']")).size() >= min);
    }

    @Then("the page URL contains {string}")
    public void urlContains(String part) {
        assertTrue(d().getCurrentUrl().contains(part));
    }
}
