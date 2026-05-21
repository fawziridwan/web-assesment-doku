package org.faw.steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.faw.pages.BasePage;
import org.faw.utils.SeleniumDriverFactory;

public class CommonStepDefinitions {

    BasePage basePage = new BasePage(SeleniumDriverFactory.getDriver());

    @Given("the user in homepage")
    public void the_user_in_homepage() {
        basePage.navigateTo("https://www.doku.com/id-ID.");
    }

    @When("user clicked menu product")
    public void user_clicked_menu_product() {
        basePage.clicked_menu_product();
    }

    @Then("I should see menu Terima Pembayaran")
    public void i_should_see_menu_terima_pembayaran() {
        basePage.isPaymentGatewayIsVisible();
    }

    @And("I clicked menu Terima Pembayaran")
    public void i_clicked_menu_terima_pembayaran() {
        basePage.clickedMenuTerimaPembayaran();
    }

    @Then("I should see headline Payment Gateway")
    public void i_should_see_headline_payment_gateway() {
        basePage.verifyTerimaPembayaranTitleHeadLine();
        basePage.headlineIsVisible();
    }
}
