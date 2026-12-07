package com.browserstack.sts.steps;

import static com.browserstack.sts.steps.UiHelper.*;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AuthSteps {
    private String email;

    @Given("I am on the login page")
    public void onLoginPage() {
        openLoginPage();
    }

    @Given("I am logged in as a random demo user")
    public void loggedInRandom() {
        loginWithRandomDemoUser();
    }

    @When("I submit the login form with {string} and {string}")
    public void submitLogin(String user, String password) {
        driver().findElement(By.id("email-input")).sendKeys(user);
        driver().findElement(By.id("password-input")).sendKeys(password);
        sleep(1000);
        driver().findElement(By.id("login-submit")).click();
    }

    @Then("the inline login error mentions {string}")
    public void loginError(String text) {
        WebElement banner = waitFor(5).until(ExpectedConditions.visibilityOfElementLocated(By.id("login-error")));
        assertTrue(banner.getText().contains(text));
        assertTrue(driver().getCurrentUrl().contains("/login"));
    }

    @Then("the password field type is {string}")
    public void passwordType(String type) {
        assertEquals(type, driver().findElement(By.id("password-input")).getAttribute("type"));
    }

    @When("I click show password")
    public void showPassword() {
        driver().findElement(By.id("show-password")).click();
    }

    @When("I log in with the first quick-select demo user")
    public void quickSelectLogin() {
        email = getFirstDemoUserEmail();
        loginUsingQuickSelect(email);
    }

    @Then("the profile page shows that user's email")
    public void profileShowsEmail() {
        openProfilePage();
        waitFor(10).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[contains(@class,'text-xl')]")));
        WebElement profileEmail = driver().findElement(By.xpath("//div[contains(@class,'text-gray-600')][1]"));
        assertTrue(profileEmail.getText().contains(email));
    }

    @When("I open the login page again")
    public void openLoginAgain() {
        openLoginPage();
    }

    @Then("I am redirected to the profile page")
    public void redirectedToProfile() {
        waitFor(5).until(ExpectedConditions.urlContains("/profile"));
        assertTrue(driver().getCurrentUrl().endsWith("/profile"));
    }

    @When("I log out from the profile page")
    public void logout() {
        openProfilePage();
        waitFor(5).until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//button[contains(text(),'Logout')]"))).click();
    }

    @Then("the login page header is shown")
    public void loginHeaderShown() {
        WebElement header = waitFor(5).until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h1[contains(text(),'Login') or contains(text(),'Welcome Back')]")));
        assertTrue(header.getText().contains("Login") || header.getText().contains("Welcome"));
    }

    @When("I click the profile button")
    public void clickProfile() {
        driver().findElement(By.id("profile-btn")).click();
    }

    @Then("I land on the login page titled {string}")
    public void landOnLogin(String title) {
        waitFor(10).until(d -> d.getCurrentUrl().contains("/login"));
        assertEquals(title, driver().findElement(By.id("login-title")).getText());
    }

    @When("I open the order history page")
    public void openOrders() {
        openOrdersPage();
    }

    @Then("the login form is shown")
    public void loginFormShown() {
        assertTrue(driver().findElement(By.id("login-submit")).isDisplayed());
    }
}
