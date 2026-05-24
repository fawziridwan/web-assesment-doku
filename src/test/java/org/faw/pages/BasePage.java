package org.faw.pages;

import org.faw.utils.Utils;
import org.faw.utils.YamlReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    // Locators moved to BasePage
    private final By menu_product = YamlReader.getLocator("homepage.produk");

    private final By terima_pembayaran = YamlReader.getLocator("homepage.nav-terima-pembayaran");
    private final By payouts = YamlReader.getLocator("homepage.nav-payouts");

    private final By checkout = YamlReader.getLocator("homepage.nav-checkout");
    private final By direct_api = YamlReader.getLocator("homepage.nav-direct-api");
    private final By plugin = YamlReader.getLocator("homepage.nav-plugin");
    private final By payment_link = YamlReader.getLocator("homepage.nav-payment-link");
    private final By digital_katalog = YamlReader.getLocator("homepage.nav-digital-katalog");
    private final By qris = YamlReader.getLocator("homepage.nav-qris");
    private final By headline_block = YamlReader.getLocator("homepage.headline-block");

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected WebElement find(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void click(By locator) {
        find(locator).click();
    }

    // Consolidated methods
    public void navigateTo(String url) {
        driver.get(url);
    }

    // Maximize your browser
    public void maximizeBrowser() {
        driver.manage().window().maximize();
    }

    public void hoverOverProductMenu() {
        Utils.hoverOverElement(driver, find(menu_product));
    }

    public boolean isAcceptPaymentsSubmenuVisible() {
        return find(terima_pembayaran).isDisplayed();
    }

    public boolean isPayoutsSubmenuVisible() {
        return find(payouts).isDisplayed();
    }

    public void clickAcceptPaymentsSubmenu() {
        click(terima_pembayaran);
    }
}
