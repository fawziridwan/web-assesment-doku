package org.faw.pages;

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

    private final By headline_block = YamlReader.getLocator("homepage.headline-block");

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected WebElement find(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    protected void click(By locator) {
        find(locator).click();
    }

    protected void type(By locator, String text) {
        find(locator).sendKeys(text);
    }

    protected String getText(By locator) {
        return find(locator).getText();
    }

    // Consolidated methods
    public void navigateTo(String url) {
        driver.get(url);
    }

    public void isPaymentGatewayIsVisible() {
        find(terima_pembayaran).isDisplayed();
    }

    public void headlineIsVisible() {
        find(headline_block).isDisplayed();
    }

    public void clicked_menu_product() {
        click(menu_product);
    }

    public void clickedMenuTerimaPembayaran() {
        click(terima_pembayaran);
    }

    public void verifyTerimaPembayaranTitleHeadLine() {
        getText(headline_block);
    }
}
