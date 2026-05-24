package org.faw.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.faw.pages.BasePage;
import org.faw.utils.SeleniumDriverFactory;
import org.junit.Assert;

public class CommonStepDefinitions {

    BasePage basePage = new BasePage(SeleniumDriverFactory.getDriver());

    @Given("the user is on the Doku homepage")
    public void the_user_is_on_the_doku_homepage() {
        basePage.navigateTo("https://www.doku.com/id-ID");
        basePage.maximizeBrowser();
    }

    @When("the user hovers over the {string} menu")
    public void the_user_hovers_over_the_menu(String menuName) {
        if ("Product".equals(menuName)) {
            basePage.hoverOverProductMenu();
        } else {
            throw new IllegalArgumentException("Unsupported menu for hovering: " + menuName);
        }
    }

    @Then("the {string} submenu should be visible")
    public void the_submenu_should_be_visible(String submenuName) {
        switch (submenuName) {
            case "Accept Payments":
                Assert.assertTrue("Accept Payments submenu is not visible", basePage.isAcceptPaymentsSubmenuVisible());
                break;
            case "Payouts":
                Assert.assertTrue("Payouts submenu is not visible", basePage.isPayoutsSubmenuVisible());
                break;
            default:
                throw new IllegalArgumentException("Unsupported submenu: " + submenuName);
        }
    }

    @When("the user clicks on the {string} submenu")
    public void the_user_clicks_on_the_submenu(String submenuName) {
        if ("Accept Payments".equals(submenuName)) {
            basePage.clickAcceptPaymentsSubmenu();
        } else {
            throw new IllegalArgumentException("Unsupported submenu for clicking: " + submenuName);
        }
    }
}
