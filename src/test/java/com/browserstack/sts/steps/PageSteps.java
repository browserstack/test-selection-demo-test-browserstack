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

public class PageSteps {
    private WebElement field;
    private String toggleClass;

    @Then("the hero title contains {string} and the subtitle contains {string}")
    public void hero(String title, String subtitle) {
        assertTrue(driver().findElement(By.id("hero-title")).getText().contains(title));
        assertTrue(driver().findElement(By.id("hero-subtitle")).getText().contains(subtitle));
    }

    @When("I click the primary call to action")
    public void primaryCta() {
        driver().findElement(By.id("primary-cta")).click();
    }

    @Then("the scenarios page is shown")
    public void scenariosShown() {
        waitFor(10).until(d -> d.getCurrentUrl().contains("/scenarios"));
        assertTrue(driver().findElement(By.id("static-id-field")).isDisplayed());
    }

    @Given("I am on the scenarios page")
    public void onScenarios() {
        openScenariosPage();
    }

    @When("I click copy share link")
    public void copyLink() {
        waitFor(5).until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(text(),'Copy share link')]"))).click();
        sleep(500);
    }

    @Then("the copied value contains {string}")
    public void copiedValue(String text) {
        assertTrue(driver().findElement(By.id("share-copy-result")).getText().trim().contains(text));
    }

    @When("I click the feature toggle")
    public void toggle() {
        WebElement btn = waitFor(5).until(ExpectedConditions.elementToBeClickable(By.id("feature-toggle-btn")));
        toggleClass = btn.getAttribute("class");
        btn.click();
    }

    @Then("the feature toggle turns blue")
    public void toggleBlue() {
        WebElement btn = driver().findElement(By.id("feature-toggle-btn"));
        waitFor(5).until(d -> !btn.getAttribute("class").equals(toggleClass));
        assertTrue(btn.getAttribute("class").contains("bg-blue-"));
    }

    @When("I type {string} into the field with id {string}")
    public void typeInto(String text, String id) {
        field = waitFor(5).until(ExpectedConditions.visibilityOfElementLocated(By.id(id)));
        field.clear();
        field.sendKeys(text);
    }

    @Then("the field value is {string}")
    public void fieldValue(String value) {
        assertEquals(value, field.getAttribute("value"));
    }

    @When("I click the submit notification button")
    public void submitNotification() {
        waitFor(5).until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[title='Submit']"))).click();
    }

    @Then("a toast titled {string} is shown")
    public void toast(String title) {
        assertTrue(waitFor(5).until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
                "//div[contains(@class,'font-semibold') and contains(normalize-space(), '" + title + "')]")))
                .isDisplayed());
    }

    @When("I click the progress button {string}")
    public void progress(String id) {
        driver().findElement(By.id(id)).click();
    }

    @Then("the progress status contains {string}")
    public void progressStatus(String text) {
        assertTrue(waitFor(5).until(ExpectedConditions.visibilityOfElementLocated(By.id("progress-status-id")))
                .getText().contains(text));
    }
}
