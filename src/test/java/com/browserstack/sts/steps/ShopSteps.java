package com.browserstack.sts.steps;

import static com.browserstack.sts.steps.UiHelper.*;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class ShopSteps {
    private static final By CARDS = By.cssSelector("[id^='product-card-']");
    private static final By BADGE = By.cssSelector("#shopping-cart-btn span");
    private int badgeBefore;
    private int itemsBefore;
    private String orderId;

    @Given("I am on the home page")
    public void onHome() {
        goHome();
    }

    @Given("I am on the products page")
    public void onProducts() {
        openProductsPage();
        badgeBefore = getCartBadgeCount();
    }

    @Then("the cart badge shows {string}")
    public void badgeShows(String value) {
        assertEquals(value, driver().findElement(BADGE).getText().trim());
    }

    @Given("I add product {int} to the cart")
    public void addProduct(int id) {
        addProductToCart(id);
    }

    @Given("I add {int} units of product {int} to the cart")
    public void addUnits(int qty, int id) {
        addProductToCart(id, qty);
    }

    @When("I open the cart")
    public void openCart() {
        openCartPage();
        itemsBefore = driver().findElements(By.id("cart-item")).size();
    }

    @Then("the cart notice asks me to log in")
    public void loginNotice() {
        WebElement notice = waitFor(5).until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(@class,'text-yellow-800')]")));
        assertTrue(notice.getText().contains("Please"));
    }

    @When("I clear the cart")
    public void clearCart() {
        waitFor(5).until(ExpectedConditions.elementToBeClickable(By.id("clear-cart-btn"))).click();
    }

    @Then("the cart is empty")
    public void cartEmpty() {
        assertTrue(waitFor(5).until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//p[contains(text(),'Your cart is empty.')]"))).isDisplayed());
    }

    @Then("the cart lists {string}")
    public void cartLists(String name) {
        WebElement el = waitFor(5).until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@id='cart-item']//div[contains(@class,'font-semibold')]")));
        assertTrue(el.getText().contains(name));
    }

    @Then("the cart item shows quantity {string}")
    public void cartItemQty(String text) {
        WebElement item = waitFor(5).until(ExpectedConditions.visibilityOfElementLocated(By.id("cart-item")));
        assertTrue(item.getText().contains(text));
    }

    @Then("incrementing then decrementing the quantity shows {string} then {string}")
    public void incDec(String up, String down) {
        By qty = By.xpath("//div[@id='cart-item']//span[contains(@id,'item-quantity')]");
        driver().findElement(By.xpath("//div[@id='cart-item']//button[text()='+']")).click();
        waitFor(5).until(ExpectedConditions.textToBe(qty, up));
        driver().findElement(By.xpath("//div[@id='cart-item']//button[text()='-']")).click();
        waitFor(5).until(ExpectedConditions.textToBe(qty, down));
    }

    @When("I remove the first cart item")
    public void removeFirst() {
        driver().findElement(By.xpath("(//div[@id='cart-item']//button[contains(text(),'Remove')])[1]")).click();
    }

    @Then("one fewer item is in the cart")
    public void oneFewer() {
        waitFor(5).until(ExpectedConditions.numberOfElementsToBe(By.id("cart-item"), itemsBefore - 1));
    }

    @When("I check out and place the order")
    public void placeOrder() {
        checkoutAndPlaceOrder();
        orderId = waitFor(5).until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("li.order-list-item"))).getAttribute("data-order-id");
    }

    @Then("the order history lists at least one order")
    public void ordersListed() {
        assertFalse(driver().findElements(By.cssSelector("li.order-list-item")).isEmpty());
    }

    @Then("the invoice modal for that order lists its line items")
    public void invoice() {
        driver().findElement(By.id("view-invoice-btn-" + orderId)).click();
        WebElement header = waitFor(5).until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h2[contains(text(),'Invoice for Order')]")));
        assertTrue(header.getText().contains(orderId));
        assertFalse(driver().findElements(By.xpath("//div[contains(@class,'shadow-lg')]//li")).isEmpty());
    }

    @Then("ordering product {int} puts a new order first in history")
    public void newOrderFirst(int id) {
        String first = orderId;
        addProductToCart(id);
        checkoutAndPlaceOrder();
        String latest = waitFor(5).until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("li.order-list-item"))).getAttribute("data-order-id");
        assertNotEquals(first, latest);
    }

    @Then("the cart badge went up by {int}")
    public void badgeUp(int n) {
        assertEquals(badgeBefore + n, getCartBadgeCount());
    }

    @Then("{int} product cards are shown")
    public void cardsShown(int n) {
        waitFor(5).until(ExpectedConditions.numberOfElementsToBe(CARDS, n));
        assertEquals(n, driver().findElements(CARDS).size());
    }

    @When("I filter the catalog by category {string} so product {int} disappears")
    public void filterCategory(String category, int hiddenId) {
        new Select(driver().findElement(By.cssSelector("select"))).selectByValue(category);
        waitFor(5).until(ExpectedConditions.numberOfElementsToBe(By.id("product-card-" + hiddenId), 0));
    }

    @Then("exactly {int} product cards remain")
    public void cardsRemain(int n) {
        assertEquals(n, driver().findElements(CARDS).size());
    }

    @When("I search products for {string}")
    public void search(String term) {
        WebElement input = driver().findElement(By.cssSelector("input[placeholder='Search products...']"));
        input.clear();
        input.sendKeys(term);
        sleep(500);
    }

    @When("I use the remove-from-cart button on product {int}")
    public void removeFromCartButton(int id) {
        WebElement btn = waitFor(5).until(ExpectedConditions.visibilityOfElementLocated(By.id("remove-from-cart-" + id)));
        badgeBefore = getCartBadgeCount();
        btn.click();
        waitFor(5).until(ExpectedConditions.textToBePresentInElementLocated(BADGE, String.valueOf(badgeBefore - 1)));
    }

    @Then("product {int} has no remove-from-cart button")
    public void noRemoveButton(int id) {
        List<WebElement> btns = driver().findElements(By.id("remove-from-cart-" + id));
        assertTrue(btns.isEmpty());
    }
}
