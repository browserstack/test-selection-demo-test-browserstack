package com.browserstack.sts.steps;

import com.browserstack.sts.support.DriverHooks;
import java.time.Duration;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Shared helpers for the demo storefront, ported from the testng-automate branch's BaseUiTest. */
public final class UiHelper {
    private static final Random RANDOM = new Random();

    private UiHelper() {
    }

    static WebDriver driver() {
        return DriverHooks.driver();
    }

    static WebDriverWait waitFor(long seconds) {
        return new WebDriverWait(driver(), Duration.ofSeconds(seconds));
    }

    static void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException ignored) {
            Thread.currentThread().interrupt();
        }
    }

    static void openPath(String path) {
        String base = DriverHooks.baseUrl().replaceAll("/+$", "");
        driver().get(base + (path.startsWith("/") ? path : "/" + path));
        sleep(5000);
    }

    static void goHome() {
        openPath("/");
        waitFor(30).until(ExpectedConditions.visibilityOfElementLocated(By.id("hero-title")));
    }

    static void openScenariosPage() {
        openPath("/scenarios");
        waitFor(30).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[contains(text(),'Scenarios')]")));
    }

    static void openLoginPage() {
        openPath("/login");
        waitFor(30).until(d -> d.getCurrentUrl().contains("/login") || d.getCurrentUrl().contains("/profile"));
    }

    static void openProductsPage() {
        openPath("/products");
        waitFor(30).until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[id^='product-card-']")));
    }

    static void openProfilePage() {
        openPath("/profile");
        waitFor(30).until(d -> d.getCurrentUrl().contains("/profile") || d.getCurrentUrl().contains("/login"));
    }

    static void openOrdersPage() {
        openPath("/orders");
        waitFor(30).until(d -> d.getCurrentUrl().contains("/orders") || d.getCurrentUrl().contains("/login"));
    }

    static void openCartPage() {
        driver().findElement(By.id("shopping-cart-btn")).click();
        waitFor(10).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[contains(text(),'Shopping Cart')]")));
    }

    static int getCartBadgeCount() {
        String text = driver().findElement(By.cssSelector("#shopping-cart-btn span")).getText().trim();
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException ex) {
            return 0;
        }
    }

    static void addProductToCart(int productId, int quantity) {
        openProductsPage();
        WebDriverWait wait = waitFor(10);
        WebElement card = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("product-card-" + productId)));
        WebElement quantityField = card.findElement(By.cssSelector("input[type='number']"));
        quantityField.clear();
        quantityField.sendKeys(String.valueOf(quantity));
        int before = getCartBadgeCount();
        WebElement addButton = card.findElement(By.id("add-to-cart-" + productId));
        wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();
        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                By.cssSelector("#shopping-cart-btn span"), String.valueOf(before + quantity)));
    }

    static void addProductToCart(int productId) {
        addProductToCart(productId, 1);
    }

    static Select getUserSelect() {
        return new Select(waitFor(10).until(ExpectedConditions.visibilityOfElementLocated(By.id("user-select"))));
    }

    static List<WebElement> getSelectableUserOptions(Select select) {
        return select.getOptions().stream()
                .filter(o -> o.getAttribute("value") != null && !o.getAttribute("value").trim().isEmpty())
                .collect(Collectors.toList());
    }

    static void completeQuickSelectLogin(Select select, String email) {
        WebDriverWait wait = waitFor(10);
        select.selectByValue(email);
        wait.until(ExpectedConditions.attributeToBe(By.id("email-input"), "value", email));
        driver().findElement(By.id("login-submit")).click();
        wait.until(ExpectedConditions.urlContains("/products"));
    }

    static void loginWithRandomDemoUser() {
        openLoginPage();
        Select select = getUserSelect();
        List<WebElement> choices = getSelectableUserOptions(select);
        if (choices.isEmpty()) {
            throw new IllegalStateException("No demo users found in the login dropdown");
        }
        completeQuickSelectLogin(select, choices.get(RANDOM.nextInt(choices.size())).getAttribute("value"));
    }

    static String getFirstDemoUserEmail() {
        openLoginPage();
        List<WebElement> options = getSelectableUserOptions(getUserSelect());
        if (options.isEmpty()) {
            throw new IllegalStateException("No demo users found in the login dropdown");
        }
        return options.get(0).getAttribute("value");
    }

    static void loginUsingQuickSelect(String email) {
        openLoginPage();
        completeQuickSelectLogin(getUserSelect(), email);
    }

    static void checkoutAndPlaceOrder() {
        openCartPage();
        driver().findElement(By.id("checkout-btn")).click();
        waitFor(5).until(ExpectedConditions.elementToBeClickable(By.id("place-order-btn"))).click();
        waitFor(10).until(ExpectedConditions.urlContains("/orders"));
    }
}
